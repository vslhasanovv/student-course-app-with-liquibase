package com.example.studentcourseapp.service;

import com.example.studentcourseapp.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @PersistenceContext
    private EntityManager em;

    public List<Student> findOlderThan20(){

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Student> cq = cb.createQuery(Student.class);
        Root<Student> root = cq.from(Student.class);

        cq.select(root).where(cb.greaterThanOrEqualTo(root.get("age"), 20));

        return em.createQuery(cq).getResultList();
    }
}
