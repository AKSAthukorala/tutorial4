package com.example.nsbmstudenthub.service;

import com.example.nsbmstudenthub.entity.Student;
import com.example.nsbmstudenthub.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public Page<Student> getStudents(int page, int size, String sortBy) {
        return studentRepository.findAll(PageRequest.of(page, size, Sort.by(sortBy)));
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
