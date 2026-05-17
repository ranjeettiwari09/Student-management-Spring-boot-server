package com.student.student.repository;

import com.student.student.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseReposotory extends JpaRepository<Course,Long> {
}
