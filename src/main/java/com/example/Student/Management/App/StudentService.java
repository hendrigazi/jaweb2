package com.example.Student.Management.App;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public StudentService() {
        students.add(new Student("2023001", "Andi Pratama", "2002-01-15", "Jakarta"));
        students.add(new Student("2023002", "Budi Santoso", "2001-05-23", "Bandung"));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student addStudent(Student student) {
        students.add(student);
        return student;
    }
}
