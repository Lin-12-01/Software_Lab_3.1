package com.example.soft_l3;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class StudentRepository {
    private final List<Student> students = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<Student> findAll() {
        return students;
    }

    public void addStudent(String name, String surname, int exam) {
        students.add(new Student(counter.getAndIncrement(), name, surname, exam));
    }
}
