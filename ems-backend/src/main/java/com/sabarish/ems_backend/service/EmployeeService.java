package com.sabarish.ems_backend.service;

import com.sabarish.ems_backend.dto.EmployeeDto;
import com.sabarish.ems_backend.entity.Employee;

import java.util.List;

public interface EmployeeService {

    public EmployeeDto createEmployee(EmployeeDto employeeDto);

    EmployeeDto getEmployeeById(Long id);

    List<EmployeeDto> getAllEmployees();

    EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);

    void deleteEmployee(Long id);
}
