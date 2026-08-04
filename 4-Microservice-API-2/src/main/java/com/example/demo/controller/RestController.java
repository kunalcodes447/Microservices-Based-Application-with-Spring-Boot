package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.client.WelcomeApiCleint;

@org.springframework.web.bind.annotation.RestController	
public class RestController {
	
	@Autowired 
	private WelcomeApiCleint apiclient;
	
	@GetMapping("/greet")
	public String greet() {
		
		String msg = "ALL THE BEST ";
		String invokeWelcomeApi = apiclient.invokeWelcomeApi();
		
		return msg +invokeWelcomeApi;
	}
}
