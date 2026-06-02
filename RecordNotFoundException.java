package com.wipro.srms.util;

public class RecordNotFoundException extends Exception {
	public RecordNotFoundException(String msg) {
		super(msg);
	}
	@Override
	public String toString() {
		return "RecordNotFoundException : Record Not Found";
	}

}
