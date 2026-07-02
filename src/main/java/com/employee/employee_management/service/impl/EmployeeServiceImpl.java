package com.employee.employee_management.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.employee.employee_management.entity.Employee;
import com.employee.employee_management.repository.EmployeeRepository;
import com.employee.employee_management.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	private final EmployeeRepository employeeRepository ;
	
	
	
	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Override
	public Employee saveEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return employeeRepository.save(employee);
	}

	 
	@Override
	public Employee getEmployeeById(Long id) {
		// TODO Auto-generated method stub
		return employeeRepository.findById(id)
				 .orElseThrow(() -> new RuntimeException("Employee not found"));
	}

	@Override
	public Employee updateEmployee(Long id, Employee employee) {
		// TODO Auto-generated method stub
		Employee existingEmployee = employeeRepository.findById(id)
		        .orElseThrow(() -> new RuntimeException("Employee not found"));

		existingEmployee.setName(employee.getName());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setSalary(employee.getSalary());

		return employeeRepository.save(existingEmployee);
		}

	@Override
	public void deleteEmployee(Long id) {
		getEmployeeById(id);
		employeeRepository.deleteById(id);		
	}

	@Override
	public List<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return employeeRepository.findAll();
	}

	
}
