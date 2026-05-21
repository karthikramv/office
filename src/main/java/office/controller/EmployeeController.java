package office.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import office.dto.EmployeeReq;
import office.dto.EmployeeResponse;
import office.service.EmployeeServiceImpl;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

	@Autowired
	private EmployeeServiceImpl serviceImpl;
	
	@PostMapping("/create")
	private ResponseEntity<String> createEmployee(EmployeeReq req) {
		String employees = serviceImpl.createEmployees(req);
		return new ResponseEntity<String>(employees, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	private ResponseEntity<EmployeeResponse> getSingleEmployee(@PathVariable ("id") int id) {
		EmployeeResponse singleEmployee = serviceImpl.getSingleEmployee(id);
		return new ResponseEntity<>(singleEmployee, HttpStatus.OK);
	}
	
	@GetMapping("/all")
	private ResponseEntity<List<EmployeeResponse>> getAllEmployee() {
		List<EmployeeResponse> allEmployees = serviceImpl.getAllEmployees();
		return new ResponseEntity<>(allEmployees, HttpStatus.OK);
	}
}
