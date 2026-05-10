package com.example.jacksondemo.controller;

import java.util.*;
import com.example.jacksondemo.entity.Student;
import com.example.jacksondemo.entity.StudentErrorResponse;
import com.example.jacksondemo.exception.studentNotFoundException;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    List<Student> students = new ArrayList<>();

    @PostConstruct
    public void loadStudents(){
        students.add(new Student("Gabriel","Belmont"));
        students.add(new Student("Artemis","Fowl"));
        students.add(new Student("Hurricane","Joe"));
        students.add(new Student("Hurricane","Frank"));
        students.add(new Student("Courage","The Cowardly Dog"));
    }

    @GetMapping("/students")
    public List<Student> getStudents() {

        return students;

    }

    @GetMapping("/students/{studentID}")
    public Student getStudent(@PathVariable int studentID) {

        if(studentID <  0 || studentID >= students.size()){
            throw new studentNotFoundException("Student ID "+"("+studentID+")"+" Not Found!! ");
        }
        return students.get(studentID);
    }
}
