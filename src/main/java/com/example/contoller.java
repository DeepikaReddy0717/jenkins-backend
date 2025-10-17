package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class contoller {
	@GetMapping("/")
	public String demo()
	{
		return "Hello Hii this is DEMO";
	}
	@GetMapping("/deepu")
	public String deepu()
	{
		return "My name is deepu";
	}
	

}
