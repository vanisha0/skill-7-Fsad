package com.university.courses;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.university.courses.exception.CourseNotFoundException;
import com.university.courses.model.Course;
import com.university.courses.service.CourseService;

class CourseServiceTest {

	private CourseService courseService;

	@BeforeEach
	void setUp() {
		courseService = new CourseService();
	}

	@Test
	void testGetAllCourses() {
		List<Course> list = courseService.getAllCourses();
		assertFalse(list.isEmpty());
		assertEquals(3, list.size());
	}

	@Test
	void testGetCourseById_valid() {
		Course c = courseService.getCourseById(1);
		assertNotNull(c);
		assertEquals("Java Programming", c.getTitle());
	}

	@Test
	void testGetCourseById_invalid() {
		assertThrows(CourseNotFoundException.class, () -> courseService.getCourseById(999));
	}

	@Test
	void testAddCourse() {
		Course c = new Course(0, "Cloud Computing", 6, 5999.0);
		Course saved = courseService.addCourse(c);
		assertTrue(saved.getCourseId() > 0);
	}

	@Test
	void testUpdateCourse_valid() {
		Course updated = new Course(0, "Java Advanced", 16, 6999.0);
		Course result = courseService.updateCourse(1, updated);
		assertEquals("Java Advanced", result.getTitle());
	}

	@Test
	void testDeleteCourse_valid() {
		courseService.deleteCourse(1);
		assertThrows(CourseNotFoundException.class, () -> courseService.getCourseById(1));
	}

	@Test
	void testSearchByTitle() {
		List<Course> results = courseService.searchByTitle("java");
		assertFalse(results.isEmpty());
	}
}
