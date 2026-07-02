package com.employee.employee_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.employee_management.entity.Employee;
import com.employee.employee_management.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

		private final EmployeeService employeeService;

		public EmployeeController(EmployeeService employeeService) {
			this.employeeService = employeeService;
			
		}
		
		@PostMapping
		public Employee addNew(@RequestBody Employee employee) {
			return employeeService.saveEmployee(employee);
		}
		
		@GetMapping
		public List<Employee> showAllEmployee(){
			return employeeService.getAllEmployees();
		}
		
		@GetMapping("/{id}")
		public Employee showEmployee(@PathVariable Long id) {
			return employeeService.getEmployeeById(id);
		}
		
		@PutMapping("/{id}")
		public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
			return employeeService.updateEmployee(id, employee);
		}
		
}
