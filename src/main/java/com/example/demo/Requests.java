package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/greeting")
public class Requests {
	
	@GetMapping("/great")
	@ResponseBody
	public String greet() {
		return "Hy my name is Tulachand";
	}
	
}
