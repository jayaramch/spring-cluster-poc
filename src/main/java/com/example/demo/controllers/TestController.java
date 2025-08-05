package com.example.demo.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.configuration.MonitoringService;
import com.example.demo.service.TestServiceImpl;

import jakarta.websocket.server.PathParam;

@RestController
public class TestController {

	private Logger logger = LoggerFactory.getLogger(TestController.class);

	@Autowired
	private TestServiceImpl serviceImpl;

	@Autowired
	private MonitoringService monitoringService;

//	@GetMapping("/test")
//	public ResponseEntity<TestResponse> get() {
//		TestResponse response = serviceImpl.findById().orElseThrow( () -> new RecordNotFoundException("40004", "Record Not found"));
//		
//		return ResponseEntity.ok(response);
//	}

	@GetMapping("/test")
	public ResponseEntity<String> get() {
		return ResponseEntity.ok("Microservice Running fine");
	}

	@GetMapping("/metrics/{port}")
	public ResponseEntity<String> metrics(@PathParam("port") String port) {
		logger.info("Metrics Received successfully {} ", port);
		return ResponseEntity.ok("Metrics received");
	}
}
