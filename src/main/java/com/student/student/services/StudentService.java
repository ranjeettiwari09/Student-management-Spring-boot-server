package com.student.student.services;

import com.student.student.entity.Student;
import com.student.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student savStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student updated) {
        return studentRepository.findById(id).map(existing -> {
            if (updated.getName() != null)           existing.setName(updated.getName());
            if (updated.getEmail() != null)          existing.setEmail(updated.getEmail());
            if (updated.getPhone() != null)          existing.setPhone(updated.getPhone());
            if (updated.getAddress() != null)        existing.setAddress(updated.getAddress());
            if (updated.getEnrollmentDate() != null) existing.setEnrollmentDate(updated.getEnrollmentDate());
            if (updated.getStatus() != null)         existing.setStatus(updated.getStatus());
            if (updated.getCourse() != null)         existing.setCourse(updated.getCourse());
            return studentRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }

    public List<Student> searchStudents(String query) {
        String q = query == null ? "" : query.toLowerCase();
        return studentRepository.findAll().stream()
                .filter(s -> (s.getName() != null && s.getName().toLowerCase().contains(q))
                          || (s.getEmail() != null && s.getEmail().toLowerCase().contains(q))
                          || (s.getPhone() != null && s.getPhone().contains(q)))
                .collect(Collectors.toList());
    }

    public java.util.Map<String, Object> getStats() {
        List<Student> all = studentRepository.findAll();
        long active = all.stream().filter(s -> s.getStatus() == Student.Status.ACTIVE).count();
        long inactive = all.stream().filter(s -> s.getStatus() == Student.Status.INACTIVE).count();
        long graduated = all.stream().filter(s -> s.getStatus() == Student.Status.GRADUATED).count();
        return java.util.Map.of(
                "total", all.size(),
                "active", active,
                "inactive", inactive,
                "graduated", graduated
        );
    }
}
