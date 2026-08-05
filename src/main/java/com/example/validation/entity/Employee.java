package com.example.validation.entity;

import org.hibernate.validator.constraints.Range;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Employee {
	@NotBlank(message = "field should not be blank")
	private String name;
	
	
	@Email(message = "enter proper email format")
	private String email;

	@NotEmpty(message = "field is mandatory")
	@Pattern(regexp = "^[0-9A-Za-z]+$", message = "invalid password")
	private String pswd;
	
//	@Min(value = 18, message="Age should be min 18+")
//	@Max(value = 20, message = "Age should not exceed above 20+")
//	
	@Range(min = 18, max = 20, message = "Age must be between 18 and 20")
	private Integer age;
}
