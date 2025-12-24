package com.example.employee_hr_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages= {"com.example.employee_hr_management","EmployeeController"})
public class EmployeeHrManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeHrManagementApplication.class, args);
	}

}
