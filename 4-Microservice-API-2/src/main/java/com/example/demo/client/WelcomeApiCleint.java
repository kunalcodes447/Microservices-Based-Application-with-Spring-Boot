package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "3-MICROSERVICE-API")
public interface WelcomeApiCleint {
	
	@GetMapping("/welcome")
	public String invokeWelcomeApi();
}
