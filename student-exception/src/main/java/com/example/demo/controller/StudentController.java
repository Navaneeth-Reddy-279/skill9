package com.example.demo.controller;

import com.example.demo.exception.StudentNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {

    // Temporary student storage
    private static Map<Integer, String> students = new HashMap<>();

    static {
        students.put(1, "Yadamakanti Navaneeth Reddy ");
        students.put(2, "John");
        students.put(3, "Priya");
    }

    @GetMapping("/{id}")
    public String getStudent(@PathVariable("id") int id) {

        String student = students.get(id);

        if(student == null){
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return "Student Name: " + student;
    }
}