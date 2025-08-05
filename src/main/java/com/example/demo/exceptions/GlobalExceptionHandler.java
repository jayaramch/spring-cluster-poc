package com.example.demo.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(value = {RecordNotFoundException.class})
	public ResponseEntity<Object> handleRecordNotFoundException(RecordNotFoundException e) {
		System.out.println("RecordNotFoundException");
		Map<String, String> body = new HashMap<>();
		body.put("message", e.getMessage());
		body.put("code", e.getErrorCode());
		
		return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
	}
}
