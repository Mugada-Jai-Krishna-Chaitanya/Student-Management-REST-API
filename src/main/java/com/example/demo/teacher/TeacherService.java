package com.example.demo.teacher;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;

    @Autowired
    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }


    public void addTeachers(Teacher teacher){
        if(teacher.getSubject()!=null){
            teacherRepository.save(teacher);
        }
        else{
            throw new IllegalStateException("Subject cannot be empty");
        }
    }

    public List<Teacher> getTeachers(){
//        return teacherRepository.findById(id).orElseThrow(()->new IllegalStateException("Teacher with ID"+id+" Doesn't exists"));
        return teacherRepository.findAll();
    }
}
