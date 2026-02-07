package com.example.demo.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping(path = "api/v1/student")
public class StudentController {
    private final StudentService studentService;

    @Autowired
    StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getStudents() {
        return studentService.getStudents();
    }

    @PostMapping
    public void addStudents(@RequestBody Student student){
        studentService.addStudents(student);
    }

    @DeleteMapping(path="/{studentId}")
    public void deleteStudents(@PathVariable("studentId") Integer id){
        studentService.deleteStudents(id);
    }

    @PutMapping(path="/{studentId}")
    public void updateStudents(@PathVariable("studentId") Integer id,
                               @RequestParam(required = false) String name,
                               @RequestParam(required = false) String email){
        studentService.updateStudents(id, name, email);
    }
}
