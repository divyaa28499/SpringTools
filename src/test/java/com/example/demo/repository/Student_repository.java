package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.models.student;

public interface student_repository extends JpaRepository<student , Integer> {

}
