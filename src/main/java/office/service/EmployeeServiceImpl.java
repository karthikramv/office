package office.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import office.dto.EmployeeReq;
import office.dto.EmployeeResponse;
import office.entity.Employees;
import office.mapper.EmployeesMapper;
import office.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeServie {

	@Autowired
	EmployeeRepository repository;

	@Override
	public String createEmployees(EmployeeReq req) {
		repository.save(EmployeesMapper.employeeReqToEmployees(req));
		return "employee created successfully";

	}

	@Override
	public EmployeeResponse getSingleEmployee(int id) {
		Employees singleEmployee = repository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("User not found"));

		return EmployeesMapper.employeesToEmployeeRes(singleEmployee);
	}

	@Override
	public List<EmployeeResponse> getAllEmployees() {
		return repository.findAll()
				.stream()
				.map(EmployeesMapper::employeesToEmployeeRes)
				.toList();
		
	}

}
