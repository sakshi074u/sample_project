package com.nit.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.entity.Employee;
import com.nit.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	
	@Autowired
	private EmployeeService service;
	
	
	  @PostMapping("/save")
	    public Employee saveEmployee(@RequestBody Employee employee) {
	        return service.saveEmpployee(employee);
	    }

	    @GetMapping("/all")
	    public Iterable<Employee> getAllEmployees() {
	        return service.getAllEmployee();
	    }

	    @GetMapping("/{id}")
	    public Optional<Employee> getEmployeeById(@PathVariable Integer id) {
	        return service.getEmployeeById(id);
	    }

	    @PutMapping("/update")
	    public Employee updateEmployee(@RequestBody Employee employee) {
	        return service.updateEmployee(employee);
	    }

	    @DeleteMapping("/delete/{id}")
	    public String deleteEmployee(@PathVariable Integer id) {
	        service.deleteEmployee(id);
	        return "Employee Deleted Successfully";
	    }
	

}
