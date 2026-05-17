package com.student.student.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String courseName;

    private String trainerName;

    @JsonManagedReference
    @OneToMany(mappedBy = "course")
    private List<Student> students;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name="department_id")
    private Department department;
}