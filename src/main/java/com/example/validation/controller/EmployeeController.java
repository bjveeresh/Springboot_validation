package com.example.validation.controller;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.validation.entity.Employee;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController 
{
	@PostMapping
	public Object dataValidation(@Valid @RequestBody Employee employee, BindingResult result) {
		
		if(result.hasErrors())
		{
			return result.getAllErrors();
		}
		else {
			return "data inserted Sucessfully";
		}
	}

}
