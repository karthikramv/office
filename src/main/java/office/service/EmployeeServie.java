package office.service;

import java.util.List;

import office.dto.EmployeeReq;
import office.dto.EmployeeResponse;

public interface EmployeeServie {
	
	String createEmployees(EmployeeReq req);

	EmployeeResponse getSingleEmployee(int id);
	
	List<EmployeeResponse> getAllEmployees();
}
