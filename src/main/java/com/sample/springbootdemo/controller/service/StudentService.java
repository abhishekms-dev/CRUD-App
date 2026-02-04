package com.sample.springbootdemo.controller.service;

import com.sample.springbootdemo.controller.model.StudentModel;

import java.util.List;

public interface StudentService {
    public StudentModel insertNewStudent(StudentModel model);
    public List<StudentModel> viewAllStudents();
    public StudentModel viewOneStudent(Integer studentId);
    public StudentModel updateStudentDetails(StudentModel model);
    public StudentModel deleteStudentDetails(Integer studentId);
}