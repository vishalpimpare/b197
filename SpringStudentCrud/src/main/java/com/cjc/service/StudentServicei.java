package com.cjc.service;

import java.util.List;

import com.cjc.model.Student;

public interface StudentServicei {
	
	public void saveStudent(Student student);
	public List<Student> getAll(String username, String password);
	public List<Student> deleteInfo(int rollno);
	public Student getSingle(int rollno);
	public List<Student> saveUpdatedData(Student student);
	public List<Student> pageStudentData(int pageno, int pagesize);
}
