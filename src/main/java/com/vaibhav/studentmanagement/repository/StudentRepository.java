package com.vaibhav.studentmanagement.repository;

import com.vaibhav.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
