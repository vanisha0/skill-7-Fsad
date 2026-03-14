package com.university.courses.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.university.courses.exception.CourseNotFoundException;
import com.university.courses.model.Course;

@Service
public class CourseService {

	// using HashMap as in-memory store (no DB needed for this task)
	private Map<Integer, Course> courseStore = new HashMap<>();
	private int idCounter = 1;

	public CourseService() {
		courseStore.put(idCounter, new Course(idCounter++, "Java Programming", 12, 4999.0));
		courseStore.put(idCounter, new Course(idCounter++, "Spring Boot Basics", 8, 3499.0));
		courseStore.put(idCounter, new Course(idCounter++, "Data Structures", 10, 2999.0));
	}

	public List<Course> getAllCourses() {
		return new ArrayList<>(courseStore.values());
	}

	public Course getCourseById(int id) {
		Course course = courseStore.get(id);
		if (course == null) {
			throw new CourseNotFoundException("No course found with id: " + id);
		}
		return course;
	}

	public Course addCourse(Course course) {
		course.setCourseId(idCounter);
		courseStore.put(idCounter, course);
		idCounter++;
		return course;
	}

	public Course updateCourse(int id, Course updatedCourse) {
		if (!courseStore.containsKey(id)) {
			throw new CourseNotFoundException("Cannot update. No course found with id: " + id);
		}
		updatedCourse.setCourseId(id);
		courseStore.put(id, updatedCourse);
		return updatedCourse;
	}

	public void deleteCourse(int id) {
		if (!courseStore.containsKey(id)) {
			throw new CourseNotFoundException("Cannot delete. No course found with id: " + id);
		}
		courseStore.remove(id);
	}

	public List<Course> searchByTitle(String title) {
		List<Course> results = new ArrayList<>();
		for (Course c : courseStore.values()) {
			if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
				results.add(c);
			}
		}
		return results;
	}
}
