package com.university.courses.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.university.courses.exception.CourseNotFoundException;
import com.university.courses.model.Course;
import com.university.courses.service.CourseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/courses")
public class CourseController {

	@Autowired
	private CourseService courseService;

	// GET /courses
	@GetMapping
	public ResponseEntity<?> getAllCourses() {
		List<Course> list = courseService.getAllCourses();
		if (list.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(msg("No courses available."));
		}
		return ResponseEntity.ok(list);
	}

	// GET /courses/{id}
	@GetMapping("/{id}")
	public ResponseEntity<?> getCourseById(@PathVariable int id) {
		try {
			Course course = courseService.getCourseById(id);
			return ResponseEntity.ok(course);
		} catch (CourseNotFoundException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(msg(e.getMessage()));
		}
	}

	// POST /courses
	@PostMapping
	public ResponseEntity<?> addCourse(@Valid @RequestBody Course course) {
		try {
			Course saved = courseService.addCourse(course);
			return ResponseEntity.status(HttpStatus.CREATED).body(saved);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(msg("Failed to add course: " + e.getMessage()));
		}
	}

	// PUT /courses/{id}
	@PutMapping("/{id}")
	public ResponseEntity<?> updateCourse(@PathVariable int id,
			@Valid @RequestBody Course course) {
		try {
			Course updated = courseService.updateCourse(id, course);
			return ResponseEntity.ok(updated);
		} catch (CourseNotFoundException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(msg(e.getMessage()));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(msg("Update failed: " + e.getMessage()));
		}
	}

	// DELETE /courses/{id}
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteCourse(@PathVariable int id) {
		try {
			courseService.deleteCourse(id);
			return ResponseEntity.ok(msg("Course with id " + id + " deleted successfully."));
		} catch (CourseNotFoundException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(msg(e.getMessage()));
		}
	}

	// GET /courses/search/{title}
	@GetMapping("/search/{title}")
	public ResponseEntity<?> searchByTitle(@PathVariable String title) {
		if (title == null || title.trim().isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(msg("Search title cannot be blank."));
		}
		List<Course> results = courseService.searchByTitle(title);
		if (results.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(msg("No courses found matching: " + title));
		}
		return ResponseEntity.ok(results);
	}

	private Map<String, String> msg(String message) {
		Map<String, String> map = new HashMap<>();
		map.put("message", message);
		return map;
	}
}
