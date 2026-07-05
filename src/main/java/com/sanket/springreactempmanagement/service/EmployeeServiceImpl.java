package com.sanket.springreactempmanagement.service;

import com.sanket.springreactempmanagement.entity.Employee;
import com.sanket.springreactempmanagement.exception.ResourceNotFoundException;
import com.sanket.springreactempmanagement.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service

@AllArgsConstructor

public class EmployeeServiceImpl implements EmployeeService {


    private final EmployeeRepository employeeRepository;



    @Override
    public List<Employee> getAllEmployees() {
        return  employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found which id "+ id));
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        return   employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
     Employee existingEmployee= employeeRepository .findById(id)
              .orElseThrow(()-> new ResourceNotFoundException("Employee not found which id "+ id));

     existingEmployee.setName(employee.getName());
     existingEmployee.setEmail(employee.getEmail());
     existingEmployee.setDepartment(employee.getDepartment());
     existingEmployee.setSalary(employee.getSalary());
     return  employeeRepository.save(existingEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with id: " + id));

        employeeRepository.delete(employee);
    }
}
