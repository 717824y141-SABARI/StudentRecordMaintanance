package com.wipro.srms.util;

public class InvalidStudentException extends Exception {
	public InvalidStudentException(String msg) {
		super(msg);
	}
	
	@Override
public String toString() {
	return "InvalidStudentException : invalid student";
}
}

