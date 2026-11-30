package com.example.student_cource_management.controller;

import com.example.student_cource_management.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Controller {

    private final StudentService studentService;

    public Controller(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/students")
    public String createStudent(@RequestParam String name) {
        studentService.createStudent(name);
        return "Student created successfully";
    }

    @PostMapping("/courses")
    public String createCourse(@RequestParam String name) {
        studentService.createCourse(name);
        return "Course created successfully";
    }

    @PostMapping("/students/{studentId}/courses/{courseId}")
    public String enrollStudent(@PathVariable Long studentId,
                                @PathVariable Long courseId) {
        studentService.enrollStudent(studentId, courseId);
        return "Student enrolled successfully";
    }
}