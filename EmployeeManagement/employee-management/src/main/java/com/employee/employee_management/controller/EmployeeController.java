package com.employee.employee_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.employee.employee_management.entity.Employee;
import com.employee.employee_management.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	@Autowired
	private final EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}

	// Get all employees
	@GetMapping
	public List<Employee> getAllEmployees() {
		return service.getAllEmployees();
	}

	// Create a new employee
	@PostMapping
	public Employee saveEmployee(@RequestBody Employee employee) {
		return service.saveEmployee(employee);
	}

	// Get employee by ID
	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable int id) {
		return service.getEmployeeById(id);
	}

	// Update employee details
	@PutMapping("/{id}")
	public Employee updateEmployee(@PathVariable int id, @RequestBody Employee updatedEmployee) {
		return service.updateEmployee(id, updatedEmployee);
	}

	// Delete employee
	@DeleteMapping("/{id}")
	public String deleteEmployee(@PathVariable int id) {
		service.deleteEmployee(id);
		return "Employee deleted successfully.";
	}
}
