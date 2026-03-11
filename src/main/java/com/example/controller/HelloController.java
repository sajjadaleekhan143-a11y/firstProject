package com.example.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/api")
public class HelloController {


	@RequestMapping("/test")	
	public String hello() {
		return "Hello World";
	}

	@RequestMapping("/test2")
	public String hello2() {
		return "This is my first";
	}

	@RequestMapping("/test3")
	public String hello3() {
		return "Spring boot Project";
	}
}