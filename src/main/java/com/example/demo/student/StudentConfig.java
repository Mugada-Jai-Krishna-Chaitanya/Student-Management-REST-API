package com.example.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;


@Configuration
public class StudentConfig {

    @Bean
    CommandLineRunner commandLineRunner(StudentRepository studentRepository){
        return args->{
            Student a = new Student("Jai","jai@gmail",LocalDate.of(2000, Month.JANUARY,1));
            Student b = new Student("Jai","jai@gmail",LocalDate.of(2000, Month.JANUARY,1));


            studentRepository.saveAll(List.of(a,b));
        };
    }
}
