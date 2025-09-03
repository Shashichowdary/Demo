package com.example.demo;

import com.example.demo.Entity.EmployeeEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

@Service
public class EmployeeService {
    // Service methods will go here

    @Autowired
    private EmployeeRepository employeeRepository;
    public ResponseEntity<?> createEmployee(EmployeeEntity employee) {
        if (employee == null) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Employee data cannot be null"));
        }

        // Validate required fields
        if (employee.getName() == null || employee.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Employee name is required"));
        }

        if (employee.getEmail() == null || !isValidEmail(employee.getEmail())) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Invalid email format"));
        }

        if (employee.getDepartment() == null || employee.getDepartment().trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Department is required"));
        }

        if (employee.getSalary() <= 0) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Salary must be greater than 0"));
        }

        // Check if email already exists
        if (employeeRepository.findByEmail(employee.getEmail()).isPresent()) {
            return ResponseEntity.badRequest()
                    .body(createErrorResponse("Email already exists"));
        }

        // Set creation timestamp
        employee.setCreatedAt(LocalDateTime.now().toString());
        employee.setUpdatedAt(LocalDateTime.now().toString());

        try {
            EmployeeEntity savedEmployee = employeeRepository.save(employee);
            return ResponseEntity.ok(savedEmployee);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(createErrorResponse("Failed to create employee: " + e.getMessage()));
        }
    }

    private Map<String, String> createErrorResponse(String message) {
        Map<String, String> error = new HashMap<>();
        error.put("error", message);
        return error;
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        Pattern pattern = Pattern.compile(emailRegex);
        return pattern.matcher(email).matches();
    }

    public EmployeeEntity getEmployeeById(int id) {
        // Logic to retrieve employee by ID from the database
        return employeeRepository.findById(id).orElse(null);
    }

    public EmployeeEntity updateEmployee(int id, EmployeeEntity updatedEmployee) {
        // Logic to update employee details in the database
        return employeeRepository.findById(id).map(employee -> {
            // Update other fields as necessary
            employee.setName(updatedEmployee.getName());
            employee.setDepartment(updatedEmployee.getDepartment());
            employee.setSalary(updatedEmployee.getSalary());
            employee.setEmail(updatedEmployee.getEmail());
            employee.setPhone(updatedEmployee.getPhone());
            employee.setAddress(updatedEmployee.getAddress());
            employee.setPosition(updatedEmployee.getPosition());
            employee.setDateOfJoining(updatedEmployee.getDateOfJoining());
            employee.setManager(updatedEmployee.getManager());
            employee.setStatus(updatedEmployee.getStatus());
            employee.setRemarks(updatedEmployee.getRemarks());
            employee.setCreatedAt(updatedEmployee.getCreatedAt());
            employee.setUpdatedAt(updatedEmployee.getUpdatedAt());
            employee.setCreatedBy(updatedEmployee.getCreatedBy());
            employee.setUpdatedBy(updatedEmployee.getUpdatedBy());
            employee.setEmergencyContact(updatedEmployee.getEmergencyContact());
            employee.setBloodGroup(updatedEmployee.getBloodGroup());
            return employeeRepository.save(employee);
        }).orElse(null);
    }
    public void deleteEmployee(int id) {
        // Logic to delete employee from the database
        employeeRepository.deleteById(id);
    }
}
