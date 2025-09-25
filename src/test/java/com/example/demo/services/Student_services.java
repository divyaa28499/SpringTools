package com.example.demo.services;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.student;
import com.example.demo.repository.student_repository;

@Service
public class student_services {
@Autowired
student_repository repo;
public  String studentadding(student s) {
	repo.save(s);
	 return "Successfully inserted";
 }
public String deletestudent(int id) {
	repo.deleteById(id);
	return "Successfully deleted";
}
public Optional<student> getstudentdetails(int id) {
	return repo.findById(id);
}
public List<student>getallstudents() {
	return repo.findAll();
}
}
