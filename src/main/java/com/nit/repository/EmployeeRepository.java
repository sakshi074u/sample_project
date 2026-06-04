package com.nit.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nit.entity.Employee;

@Repository
public interface EmployeeRepository  extends CrudRepository<Employee, Integer>{
	

}
