package com.example.enrollment.controller;

import com.example.enrollment.dto.StudentResponse;
import com.example.enrollment.service.EnrollmentService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public record StudentRequest(
            String name,
            String email
    ) {}

    public record CourseRequest(
            String name,
            String description
    ) {}

    @PostMapping("/students")
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse createStudent(
            @RequestBody StudentRequest request) {

        return enrollmentService.createStudent(
                request.name(),
                request.email()
        );
    }

    @PostMapping("/courses")
    @ResponseStatus(HttpStatus.CREATED)
    public Long createCourse(
            @RequestBody CourseRequest request) {

        return enrollmentService.createCourse(
                request.name(),
                request.description()
        );
    }

    @PutMapping("/students/{studentId}/courses/{courseId}")
    public StudentResponse enrollStudent(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        return enrollmentService.enrollStudent(
                studentId, courseId
        );
    }

    @DeleteMapping("/students/{studentId}/courses/{courseId}")
    public StudentResponse withdrawStudent(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {

        return enrollmentService.withdrawStudent(
                studentId, courseId
        );
    }

    @GetMapping("/students/{studentId}")
    public StudentResponse getStudent(
            @PathVariable Long studentId) {

        return enrollmentService.getStudent(studentId);
    }

    @GetMapping("/students")
    public List<StudentResponse> getAllStudents() {

        return enrollmentService.getAllStudents();
    }

    @DeleteMapping("/students/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(
            @PathVariable Long studentId) {

        enrollmentService.deleteStudent(studentId);
    }
}