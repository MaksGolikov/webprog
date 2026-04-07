package com.example.webprog.service;

import com.example.webprog.model.Student;

import java.util.List;

public interface StudentService {
    List<Student> getAll();

    void addStudent(Student student);

    List<Student> searchByName(String name);
}
