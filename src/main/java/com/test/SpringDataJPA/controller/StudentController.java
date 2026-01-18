package com.test.SpringDataJPA.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.SpringDataJPA.entity.Student;
import com.test.SpringDataJPA.service.StudentService;



@RestController
@RequestMapping("/students")
public class StudentController {
	
	
	
	private  StudentService service;
	
	
	public StudentController(StudentService service) {
		this.service = service;
	}
	
	//Get all
	@GetMapping
	public List<Student> getAllStudents(){
		return service.getAllStudents();
	}
	
	//Get by id
	
	@GetMapping("/{id}")
	
	public Student getStudentById(@PathVariable Long id) {
		return service.getStudentById(id);
	}
	
	
	//Post
	@PostMapping
	public Student createStudent(@RequestBody Student student) {
		return service.createStudent(student);
	}
	
	
	//Put
	@PutMapping("/{id}")
	
	public Student updateStudent(
			
			@PathVariable Long id,
			@RequestBody Student student) {
		return service.createStudent(student);
	}
	
	
	//delete by id
	@DeleteMapping("/{id}")
	
	public String deleteStudentById(@PathVariable int id) {
		service.deleteStudentById(id);
		return "Student deleted with id" + id;
	}
	
	//Delete all
	
	@DeleteMapping
	public String deleteAllStudents() {
		service.deleteAllStudents();
		return "All Students deleted";
	}
	
	
}
