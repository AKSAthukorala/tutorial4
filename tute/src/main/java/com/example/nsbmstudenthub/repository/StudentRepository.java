package com.example.nsbmstudenthub.repository;

import com.example.nsbmstudenthub.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
