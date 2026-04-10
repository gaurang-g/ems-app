package gbgroups.com.ems_backend.service;

import gbgroups.com.ems_backend.Dto.EmployeeDto;

import java.util.List;

public interface EmployeeService
{
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto getEmployeeById(Long employeeId);

    List<EmployeeDto> getAllEmployee();
    EmployeeDto updateEmployee(Long employeeId , EmployeeDto updatedEmployee);
    void deleteEmployee(Long employeeId);

}

