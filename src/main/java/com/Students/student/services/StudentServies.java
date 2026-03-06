package com.Students.student.services;

import com.Students.student.entity.Student;
import com.Students.student.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServies {

    @Autowired
    StudentRepository studentRepository;

    public String saveStudentData(Student student) {
        try{
        studentRepository.save(student);
        return "done";
        }catch (RuntimeException e){
return " Roll Number Already Exists";
        }

    }
}
