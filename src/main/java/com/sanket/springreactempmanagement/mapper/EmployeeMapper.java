package com.sanket.springreactempmanagement.mapper;


import com.sanket.springreactempmanagement.dto.EmployeeRequestDto;
import com.sanket.springreactempmanagement.dto.EmployeeResponseDto;
import com.sanket.springreactempmanagement.entity.Employee;

public class EmployeeMapper {

    // Request DTO -> Entity
    public static Employee toEntity(
            EmployeeRequestDto dto) {

        Employee employee = new Employee();

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());

        return employee;
    }

    // Entity -> Response DTO
    public static EmployeeResponseDto toResponseDto(
            Employee employee) {

        EmployeeResponseDto dto =
                new EmployeeResponseDto();

        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setDepartment(employee.getDepartment());
        dto.setSalary(employee.getSalary());

        return dto;
    }
}