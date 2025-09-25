package com.example.demo.models;



import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.services.student_services;
@RestController
@RequestMapping("/api/v1")
public class student_controller {
@Autowired
student_services service;
@PostMapping("/student")
public String studentadding( student s) {
	return service.studentadding(s);
}
@DeleteMapping("/delete/{id}")
public String deletestudent(int id) {
	return service.deletestudent(id);
}
@GetMapping("/getstudent/{id}")
public Optional<student> getstudent(int id) {
	return service.getstudentdetails(id);
}
@GetMapping("/getall")
public List<student> getall() {
	return service.getallstudents();
}
}
