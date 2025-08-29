package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@GetMapping("/")
	public String index() {
		return "Hi, I'm Aamir Ali. How are you? Welcome to the world of Spring Boot!, Bye";
	}

}
