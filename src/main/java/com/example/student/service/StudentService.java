package com.example.student.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;

@Service
public class StudentService {
	StudentRepository stuRepo;
	
	public StudentService(StudentRepository stuRepo) {
		super();
		this.stuRepo = stuRepo;
	}

	public void createStudent(Student st) {
		stuRepo.save(st);
	}

	public Student getStudentByRoll(int roll) {
		Student st = stuRepo.findById(roll).orElse(null);
		return st;
	}
	
	public List<Student> getAllStudents(){
		List<Student> stList = stuRepo.findAll();
		return stList;
	}

	public void updateStudent(Student st) {
		stuRepo.save(st);	
	}

	public void delete(int roll) {
		stuRepo.deleteById(roll);
	}

	public List<Student> getByAge(int age) {
		List<Student> ListStu = (List<Student>) stuRepo.findByAge(age);
		return ListStu;
	}

	public Student getByEmail(String email) {
		Student st = stuRepo.findByEmail(email);
		return st;
		}
}
