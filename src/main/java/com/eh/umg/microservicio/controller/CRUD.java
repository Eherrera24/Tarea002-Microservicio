package com.eh.umg.microservicio.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo")
public class CRUD {
	
	@GetMapping("/get")
	public String getCRUD() {
		return "Se utilizó el método GET";
	}
	
	@PostMapping("/post")
	public String postCRUD() {
		return "Se utilizó el método POST";
	}			
	@PutMapping("/put")
	public String putCRUD( ) {
		return "Se utilizó el método PUT";
	}
	
	@DeleteMapping("/delete")
	public String deleteCRUD() {
		return "Se utilizó el método DELETE";

	}

}
