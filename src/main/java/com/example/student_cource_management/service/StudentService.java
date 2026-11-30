package com.example.student_cource_management.service;

import com.example.student_cource_management.entity.Course;
import com.example.student_cource_management.entity.Student;
import com.example.student_cource_management.repository.CourseRepository;
import com.example.student_cource_management.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository CourseRepository){
        this.studentRepository = studentRepository;
        this.courseRepository = CourseRepository;
    }
    public Student createStudent(String name){
        Student student = new Student();
        return studentRepository.save(student);
    }
    public Course createCourse(String name){
        Course course = new Course(name);
        return courseRepository.save(course);
    }
    @Transactional
    public Student enrollStudent(Long studentId, Long courseId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.getCourses().add(course);

        course.getStudents().add(student);

        return studentRepository.save(student);
    }
}
