package com.cjc.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.cjc.model.Student;

public class StudentService implements StudentServicei{
	
	@Autowired
	StudentRepository sr;
	
	@Override
	public void saveStudent(Student student)
	{
		sr.save(student);
	}
	
	@Override
	public List<Student> getAll(String username, String password)
	{
		if(username.equalsIgnoreCase("admin") && password.equalsIgnoreCase("admin"))
		{
			List<student> list=(List<student>) sr.
		}
	}

}
