package gbgroups.com.ems_backend.service.impl;

import gbgroups.com.ems_backend.Dto.EmployeeDto;
import gbgroups.com.ems_backend.Exception.resourceNotFoundExcep;
import gbgroups.com.ems_backend.entity.Employee;
import gbgroups.com.ems_backend.mapper.EmployeeMapper;
import gbgroups.com.ems_backend.repository.EmployeeRepo;
import gbgroups.com.ems_backend.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService
{
private EmployeeRepo employeeRepo;
    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto)
    {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmployee = employeeRepo.save(employee);


        return  EmployeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId)
    {
       Employee employee =  employeeRepo.findById(employeeId)
                .orElseThrow(()->
                        new resourceNotFoundExcep(("Employee with this id is not found in database"+employeeId)));

        return  EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployee()
    {
        List<Employee> employees = employeeRepo.findAll();
        return employees.stream().map((employee) -> EmployeeMapper.mapToEmployeeDto(employee))
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee)
    {
        Employee employee = employeeRepo.findById(employeeId).orElseThrow(
                ()-> new resourceNotFoundExcep("Employee is not exist with the given id "+employeeId)
        );
        employee.setFirstName(updatedEmployee.getFirstName());
        employee.setLastName(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());
        Employee updatedEmployeeObj = employeeRepo.save(employee);

        return EmployeeMapper.mapToEmployeeDto(updatedEmployeeObj);
    }

    @Override
    public void deleteEmployee(Long employeeId)
    {
        Employee employee = employeeRepo.findById(employeeId).orElseThrow(
                ()-> new resourceNotFoundExcep("Employee is not exist with the given id "+employeeId)
        );
        employeeRepo.deleteById(employeeId);

    }
}
