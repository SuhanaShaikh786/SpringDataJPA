package com.test.SpringDataJPA.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.test.SpringDataJPA.entity.Student;
import com.test.SpringDataJPA.repository.StudentRepository;





@Service
public class StudentService {
	
	
	private final  StudentRepository repository;
	
	public StudentService(StudentRepository repository) {
		this.repository = repository;
	}
	
	//GET all
	public List<Student> getAllStudents(){
		return repository.findAll();
	}
	
	
	//GET by id
	public Student getStudentById(long id) {
		return repository.findById(id).orElse(null);
	}
	
	
	//post 
	public Student createStudent(Student student) {
		return repository.save(student);
	}
	
	public Student updateStudent(int id, Student student) {
		student.setId(id);
		return repository.save(student);
	}
	
	//delete by id
	
	public void deleteStudentById(long id) {
		repository.deleteById(id);
	}
	
	public void deleteAllStudents() {
		repository.deleteAll();
	}
	
	
	
	

}
