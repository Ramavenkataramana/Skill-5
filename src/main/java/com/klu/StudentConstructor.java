package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.classmate.Annotations;

@Component
public class StudentConstructor {

	@Autowired
	private Student student;
	StudentConstructor(Student student)
	{
		this.student=student;
	}
	
	public void conDisplay()
	{
		student.display();
		System.out.println("Constructor injection done with Annotations...");
	}
	
}
