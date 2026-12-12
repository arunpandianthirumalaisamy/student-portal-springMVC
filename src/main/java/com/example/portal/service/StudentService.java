package com.example.portal.service;

import com.example.portal.model.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {

    // In-memory storage: data is lost when the application stops
    private final List<Student> students = new CopyOnWriteArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public List<Student> getAll() {
        return students;
    }

    public Student getById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Student> search(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    public void save(Student student) {
        if (student.getId() == null) {
            student.setId(counter.getAndIncrement());
            students.add(student);
        } else {
            Student existing = getById(student.getId());
            if (existing != null) {
                existing.setName(student.getName());
                existing.setEmail(student.getEmail());
                existing.setAge(student.getAge());
                existing.setCourse(student.getCourse());
            }
        }
    }

    public void delete(Long id) {
        students.removeIf(s -> s.getId().equals(id));
    }

    public List<String> getCourses() {
        return List.of("Java", "Spring Boot", "Python", "React", "SQL");
    }
}
