package com.example.demo.service;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.demo.responses.TestResponse;

@Component
public class TestServiceImpl {

	public Optional<TestResponse> findById() {
		return Optional.empty();
	}

}
