package com.example.enrollment.service;

import com.example.enrollment.entity.Student;
import com.example.enrollment.entity.Course;
import com.example.enrollment.dto.StudentResponse;
import com.example.enrollment.repository.StudentRepository;
import com.example.enrollment.repository.CourseRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Transactional
    public StudentResponse createStudent(
            String name, String email) {

        Student student = new Student(name, email);

        return StudentResponse.from(
                studentRepository.save(student)
        );
    }

    @Transactional
    public Long createCourse(
            String name, String description) {

        Course course = new Course(name, description);

        return courseRepository.save(course).getId();
    }

    @Transactional
    public StudentResponse enrollStudent(
            Long studentId, Long courseId) {

        Student student = findStudent(studentId);
        Course course = findCourse(courseId);

        student.enrollCourse(course);

        return StudentResponse.from(student);
    }

    @Transactional
    public StudentResponse withdrawStudent(
            Long studentId, Long courseId) {

        Student student = findStudent(studentId);
        Course course = findCourse(courseId);

        student.withdrawCourse(course);

        return StudentResponse.from(student);
    }

    @Transactional(readOnly = true)
    public StudentResponse getStudent(Long studentId) {

        Student student = findStudent(studentId);

        return StudentResponse.from(student);
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {

        return studentRepository.findAllWithCourses()
                .stream()
                .map(StudentResponse::from)
                .toList();
    }

    @Transactional
    public void deleteStudent(Long studentId) {

        Student student = findStudent(studentId);

        studentRepository.delete(student);
    }

    private Student findStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Student not found"
                ));
    }

    private Course findCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Course not found"
                ));
    }
}