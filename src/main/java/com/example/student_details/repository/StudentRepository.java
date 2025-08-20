package com.example.student_details.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.student_details.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
