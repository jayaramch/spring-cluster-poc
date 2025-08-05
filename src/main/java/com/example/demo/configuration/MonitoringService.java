package com.example.demo.configuration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class MonitoringService {

	@Autowired
	private ServerProperties serverProperties;
	
	private Logger logger = LoggerFactory.getLogger(MonitoringService.class);
	
	@PostConstruct
	public void init() {
		logger.info("MonitorinService INIT ====> ");
	}
	
	@PreDestroy
	public void cleanup() {
		logger.info("MonitorinService cleanup ===> ");
		logger.info("MonitoringService port {} ", serverProperties.getPort());
		logger.info("MonitoringService port {} ", serverProperties.getAddress());
	}
}
