package com.test.SpringDataJPA.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.SpringDataJPA.entity.Student;

public  interface StudentRepository extends JpaRepository<Student,Long>{
	
}