package com.example.employeemanagement.service;

import com.example.employeemanagement.exception.EmployeeNotFoundException;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees() {
        logger.info("Fetching all employees from database");
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        logger.info("Fetching employee with id: {}", id);
        return employeeRepository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Employee not found with id: {}", id);
                    return new EmployeeNotFoundException(id);
                });
    }

    public Employee addEmployee(Employee employee) {
        try {
            logger.info("Adding new employee: {}", employee);
            employee.setId(null);
            return employeeRepository.save(employee);
        } catch (RuntimeException ex) {
            logger.error("Error while adding employee: {}", employee, ex);
            throw ex;
        }
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {
        try {
            logger.info("Updating employee with id: {} using data: {}", id, employeeDetails);
            Employee employee = getEmployeeById(id);
            employee.setFullName(employeeDetails.getFullName());
            employee.setDepartment(employeeDetails.getDepartment());
            employee.setSalary(employeeDetails.getSalary());
            return employeeRepository.save(employee);
        } catch (EmployeeNotFoundException ex) {
            throw ex;
        } catch (RuntimeException ex) {
            logger.error("Error while updating employee with id: {}", id, ex);
            throw ex;
        }
    }

    public void deleteEmployee(Long id) {
        try {
            logger.info("Deleting employee with id: {}", id);
            Employee employee = getEmployeeById(id);
            employeeRepository.delete(employee);
        } catch (EmployeeNotFoundException ex) {
            throw ex;
        } catch (RuntimeException ex) {
            logger.error("Error while deleting employee with id: {}", id, ex);
            throw ex;
        }
    }
}
