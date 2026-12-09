package com.example.student.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.entity.Student;
import com.example.student.service.StudentService;

@RestController
public class StudentController {
	StudentService stuserv;
	
	public StudentController(StudentService stuserv) {
        this.stuserv = stuserv;
    }
	
	@PostMapping("/create")
	public String create(@RequestBody Student st) {
		stuserv.createStudent(st);
		return "Student is saved";
	}
	
	@GetMapping("/get/{roll}")
	public Student getRoll(@PathVariable int roll) {
		Student st = stuserv.getStudentByRoll(roll);
		return st;
	}
	
	@GetMapping("/getAllStudents")
	public List<Student> getAllStudents(){
		return stuserv.getAllStudents();
	}
	
	@PutMapping("/updateStudentByRoll/{roll}")
	public String update(@PathVariable int roll, @RequestBody Student st) {
		st.setRoll(roll);
		stuserv.updateStudent(st);
		return "Student is Updated";
	}
	
	@DeleteMapping("/deleteStudentByRoll/{roll}")
	public String delete(@PathVariable int roll) {
		stuserv.delete(roll);
		return "Student Deleted";
	}
	
	@GetMapping("/getStudentByEmail/{email}")
	public Student getEmail(@PathVariable String email) {
		return stuserv.getByEmail(email);
	}
	
	@GetMapping("/getStudentByAge/{age}")
	public List<Student> getAge(@PathVariable int age){
		return stuserv.getByAge(age);
	}
}
