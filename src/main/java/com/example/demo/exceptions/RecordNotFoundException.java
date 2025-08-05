package com.example.demo.exceptions;

public class RecordNotFoundException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	private final String errorCode;

	public RecordNotFoundException(String errorCode, String message) {
		super(message);
		this.errorCode = errorCode;
	}
	
	public String getErrorCode() {
		return errorCode;
	}
}
