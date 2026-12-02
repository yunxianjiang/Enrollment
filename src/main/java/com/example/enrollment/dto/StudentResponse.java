package com.example.enrollment.dto;

import com.example.enrollment.entity.Student;
import java.util.List;

public record StudentResponse(
        Long id,
        String name,
        String email,
        List<CourseResponse> courses
) {

    public record CourseResponse(
            Long id,
            String name
    ) {}

    public static StudentResponse from(Student student) {

        List<CourseResponse> courses = student.getCourses()
                .stream()
                .map(course -> new CourseResponse(
                        course.getId(),
                        course.getName()
                ))
                .toList();

        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                courses
        );
    }
}
