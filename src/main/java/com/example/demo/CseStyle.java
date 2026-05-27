package com.example.demo;

public class CseStyle {
private String message;
private String code;
private String error;
private String classtype;
public String getMessage() {
	return message;
}
public void setMessage(String message) {
	this.message = message;
}
public String getCode() {
	return code;
}
public void setCode(String code) {
	this.code = code;
}
public String getError() {
	return error;
}
public void setError(String error) {
	this.error = error;
}
public String getClasstype() {
	return classtype;
}
public void setClasstype(String classtype) {
	this.classtype = classtype;
}
public CseStyle(String message, String code, String error, String classtype) {
	super();
	this.message = message;
	this.code = code;
	this.error = error;
	this.classtype = classtype;
}
public CseStyle() {
	super();
	// TODO Auto-generated constructor stub
}

}
