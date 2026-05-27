package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CseAdviceException {
	@ExceptionHandler(NoStudentFoundException.class)
public ResponseEntity<CseStyle> nodata(NoStudentFoundException ex){
	return  new ResponseEntity<CseStyle>(
			new CseStyle(ex.getMessage(),"No Student","No data found for Id","CseEntity"),
			HttpStatus.NOT_FOUND);
}
}