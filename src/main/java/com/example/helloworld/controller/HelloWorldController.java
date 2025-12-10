package com.example.helloworld.controller;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.ExpenseModel;

@RestController
public class HelloWorldController {

    @GetMapping("/hello")
    public String sendGreetings() {
        return "Hello, World!";
    }
    
    @GetMapping("/getlist")
    public List<ExpenseModel> getList() {
    	return Arrays.asList(new ExpenseModel("IPhone", 45000, "Mobile", "Hyderabad", new Date())
    			,new ExpenseModel("Sasung", 15000, "Mobile", "Hyderabad", new Date()));
    }
}
