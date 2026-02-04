package com.sample.springbootdemo.controller.repository;

import com.sample.springbootdemo.controller.model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentModel,Integer> {
}
