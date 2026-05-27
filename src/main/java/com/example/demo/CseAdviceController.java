package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CseAdviceController {
@GetMapping("/cse/{id}")
public ResponseEntity<CseEntity> getById(@PathVariable int id)
{
	if(id!=5)
	{
		throw new NoStudentFoundException("student not exists"+id);
	}
	return ResponseEntity.ok(new CseEntity(id,"durga"));
}
}
