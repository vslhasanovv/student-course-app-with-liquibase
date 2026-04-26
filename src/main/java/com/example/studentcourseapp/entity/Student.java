package com.example.studentcourseapp.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@NamedQuery(
        name = "Student.findByName",
        query = "SELECT s FROM Student s WHERE s.name = :name"
)
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Integer age;

    @ManyToMany
    @JoinTable(
            name = "student_course",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private Set<Course> courses;
}
