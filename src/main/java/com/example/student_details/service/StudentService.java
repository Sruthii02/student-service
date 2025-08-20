package com.example.student_details.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.student_details.entity.Student;
import com.example.student_details.repository.StudentRepository;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repo;

    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    @Cacheable(value = "students")
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    @Cacheable(value = "student", key = "#id")
    public Student getStudentById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Student updateStudent(Long id, Student student) {
        Student existing = getStudentById(id);
        existing.setName(student.getName());
        existing.setAge(student.getAge());
        existing.setDepartment(student.getDepartment());
        return repo.save(existing);
    }

    @CacheEvict(value = { "students", "student" }, allEntries = true)
    public void deleteStudent(Long id) {
        repo.deleteById(id);
    }
}
