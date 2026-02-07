package com.example.demo.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;


    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    public void addStudents(Student student) {
        Optional<Student> studentsByEmail=studentRepository.findStudentsByEmail(student.getEmail());
        if(studentsByEmail.isPresent()){
            throw new IllegalStateException("Email already exists.");
        }
        else{
            studentRepository.save(student);
        }
    }

    public void deleteStudents(Integer id) {
        Optional<Student> studentById = studentRepository.findById(id);
        if(studentById.isPresent()){
            studentRepository.deleteById(id);
        }
        else{
            throw new IllegalStateException("Student ID: "+ id + " does not exists.");
        }
    }

    @Transactional
    public void updateStudents(Integer id, String name, String email) {
        Student student = studentRepository.findById(id).orElseThrow(()->
                                        new IllegalStateException("Student ID: "+id+" does not exists to update."));

        if(email!=null && email.length()>0 && !email.equals(student.getEmail())){
            Optional<Student> studentByEmail = studentRepository.findStudentsByEmail(email);
            if(studentByEmail.isPresent()){
                throw new IllegalStateException("Email already taken to update.");
            }
            else{
                student.setEmail(email);
            }
        }

        if(name!=null && name.length()>0 && !name.equals(student.getName())){
            student.setName(name);
        }

    }
}
