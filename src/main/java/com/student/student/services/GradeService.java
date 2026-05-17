package com.student.student.services;

import com.student.student.entity.Grade;
import com.student.student.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradeService {

    @Autowired
    private GradeRepository gradeRepository;

    public Grade saveGrade(Grade grade) {
        return gradeRepository.save(grade);
    }

    public List<Grade> getAllGrades() {
        return gradeRepository.findAll();
    }

    public List<Grade> getGradesByStudent(Long studentId) {
        return gradeRepository.findByStudentId(studentId);
    }

    public List<Grade> getGradesByCourse(Long courseId) {
        return gradeRepository.findByCourseId(courseId);
    }

    public Grade updateGrade(Long id, Grade updated) {
        return gradeRepository.findById(id).map(existing -> {
            if (updated.getMarks() != null)       existing.setMarks(updated.getMarks());
            if (updated.getLetterGrade() != null) existing.setLetterGrade(updated.getLetterGrade());
            if (updated.getSemester() != null)    existing.setSemester(updated.getSemester());
            if (updated.getStudent() != null)     existing.setStudent(updated.getStudent());
            if (updated.getCourse() != null)      existing.setCourse(updated.getCourse());
            return gradeRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Grade not found with id: " + id));
    }

    public void deleteGrade(Long id) {
        if (!gradeRepository.existsById(id)) {
            throw new RuntimeException("Grade not found with id: " + id);
        }
        gradeRepository.deleteById(id);
    }
}
