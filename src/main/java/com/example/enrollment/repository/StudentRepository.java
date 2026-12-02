package com.example.enrollment.repository;

import com.example.enrollment.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    @Query("""
        SELECT DISTINCT s
        FROM Student s
        LEFT JOIN FETCH s.courses
        """)
    List<Student> findAllWithCourses();
}