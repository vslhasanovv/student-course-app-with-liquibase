package com.example.studentcourseapp.repository;

import com.example.studentcourseapp.entity.Student;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByName(String name);

    @EntityGraph(attributePaths = {"courses"})
    List<Student> findAll();

}
