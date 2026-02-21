package com.paflab.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController //Applying the endpoint through the annotation
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@GetMapping("/") //Creating the root endpoint
	public String rootEndpoint(){
		String message = "Siuuuuuuuu !!!";
		return message;
	}

	@GetMapping("/hello") //Creating the root endpoint
	public String helloEndpoint(){
		return "Hello Siuuuuuuu !!!";
	}

	@GetMapping("/greet") //Creating the root endpoint
	public String greetEndpoint(){
		return "Welcome to Spring Boot!";
	}

	@GetMapping("/greet/{name}")
	public String greetEndpoint(@PathVariable String name, @RequestParam(required = false) String message) {
		if (message != null && !message.isBlank()) {
			return "Hello " + name + "! " + message;
		}
		return "Hello " + name + "! Welcome to Spring Boot!";
	}

}
