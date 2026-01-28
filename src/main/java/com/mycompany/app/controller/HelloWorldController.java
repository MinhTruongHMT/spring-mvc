package com.mycompany.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloWorldController {
	@GetMapping("/")
	public String hello(Model model) {
		model.addAttribute("message", "Hello, Spring MVC!");
		return "helloworld";
	}
}
