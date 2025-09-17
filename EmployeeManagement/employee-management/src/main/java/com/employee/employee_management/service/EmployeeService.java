package com.employee.employee_management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.employee_management.entity.Employee;
import com.employee.employee_management.repository.EmployeeRepository;

import java.util.List;

@Service
public class EmployeeService {
	@Autowired
	private final EmployeeRepository repository;

	public EmployeeService(EmployeeRepository repository) {
		this.repository = repository;
	}

	// Get all employees
	public List<Employee> getAllEmployees() {
		return repository.findAll();
	}

	// Save a new employee
	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}

	// Get employee by ID
	public Employee getEmployeeById(int id) {
		return repository.findById(id).orElse(null);
	}

	// Update employee details
	public Employee updateEmployee(int id, Employee updatedEmployee) {
		Employee existingEmployee = repository.findById(id).orElse(null);
		if (existingEmployee != null) {
			existingEmployee.setName(updatedEmployee.getName());
			existingEmployee.setEmail(updatedEmployee.getEmail());
			existingEmployee.setDepartment(((Employee) updatedEmployee).getDepartment());
			return repository.save(existingEmployee);
		}
		return null;
	}

	// Delete employee by ID
	public void deleteEmployee(int id) {
		repository.deleteById(id);
	}

}
