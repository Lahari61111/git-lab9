package com.university.studentexception.controller;

import org.springframework.web.bind.annotation.*;

import com.university.studentexception.entity.Student;
import com.university.studentexception.exception.InvalidInputException;
import com.university.studentexception.exception.StudentNotFoundException;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id) {

        if(id <= 0) {
            throw new InvalidInputException("Student ID must be positive");
        }

        if(id != 1) {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return new Student(1,"Rahul","Computer Science");
    }
}