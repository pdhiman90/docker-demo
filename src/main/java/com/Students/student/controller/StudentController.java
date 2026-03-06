package com.Students.student.controller;

import com.Students.student.dto.APIResponse;
import com.Students.student.entity.Student;
import com.Students.student.services.StudentServies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


// http://localhost:3000/api/v1/student
@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    @Autowired
    StudentServies studentServies;


@PostMapping("/save")
public ResponseEntity<APIResponse> registerStudent(@RequestBody Student student)
{
    String status = studentServies.saveStudentData(student);
    APIResponse<String> response = new APIResponse<String>();
    if(status.equals("done")){

        response.setMessage("Registration Done");
        response.setData(status);
        response.setStatus(201);
       return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    response.setMessage("Registration Failed");
    response.setData(status);
    response.setStatus(501);
    return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
}

}
