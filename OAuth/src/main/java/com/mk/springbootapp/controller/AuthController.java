package com.mk.springbootapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthController {

	@GetMapping("/public")
	public String publicApi() {
		return "This is Public API";
	}

	@GetMapping("/private")
	public String privateApi() {
		return "/Authentcated";
	}
}
