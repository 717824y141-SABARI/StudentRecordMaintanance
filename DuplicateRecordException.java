package com.wipro.srms.util;

public class DuplicateRecordException extends Exception{
	public DuplicateRecordException(String msg) {
		super (msg);
	}
	@Override
	public String toString() {
		return "DuplicateRecordException : Duplicate Record Found";
	}

}
