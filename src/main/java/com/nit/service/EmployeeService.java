package com.nit.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Employee;
import com.nit.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository repo;
	
	public Employee saveEmpployee(Employee emp)
	{
		return repo.save(emp);
	}
	
	public Iterable <Employee> getAllEmployee()
	{
		return repo.findAll();
	}
	
	public Optional<Employee> getEmployeeById(Integer id)
	{
		return repo.findById(id);
	}
	
	public Employee updateEmployee(Employee emp)
	{
		return repo.save(emp);
	}
	public void deleteEmployee(Integer id1)
	{
	 repo.deleteById(id1);
	}

}
