package com.student.student.services;

import com.student.student.entity.Course;
import com.student.student.repository.CourseReposotory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseReposotory courseReposotory;

    public Course saveCourse(Course course) {
        return courseReposotory.save(course);
    }

    public List<Course> getAllCourse() {
        return courseReposotory.findAll();
    }

    public Course getCourseById(Long id) {
        return courseReposotory.findById(id).orElse(null);
    }

    public Course updateCourse(Long id, Course updated) {
        return courseReposotory.findById(id).map(existing -> {
            if (updated.getCourseName() != null)  existing.setCourseName(updated.getCourseName());
            if (updated.getTrainerName() != null) existing.setTrainerName(updated.getTrainerName());
            if (updated.getDepartment() != null)  existing.setDepartment(updated.getDepartment());
            return courseReposotory.save(existing);
        }).orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
    }

    public void deleteCourse(Long id) {
        if (!courseReposotory.existsById(id)) {
            throw new RuntimeException("Course not found with id: " + id);
        }
        courseReposotory.deleteById(id);
    }
}

