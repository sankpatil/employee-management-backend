package com.sanket.springreactempmanagement.service;

import com.sanket.springreactempmanagement.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> getAllEmployees();
    Employee getEmployeeById(Long id);
    Employee saveEmployee(Employee employee);
    Employee updateEmployee( Long id ,Employee employee);
    void deleteEmployee(Long id);
}
