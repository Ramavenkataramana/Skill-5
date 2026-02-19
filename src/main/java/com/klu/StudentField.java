package com.klu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StudentField {
	@Autowired
	private Student student;

	public void fieldDisplay() {
	    System.out.println("Field injection working!");
	}


}
