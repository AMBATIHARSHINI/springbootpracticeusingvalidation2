package com.example.demo;

public class NoStudentFoundException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
  public NoStudentFoundException()
  {
	  super();
  }
  public NoStudentFoundException(String message)
  {
	  super(message);
  }
}
