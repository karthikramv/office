package office.mapper;

import lombok.Data;
import office.dto.EmployeeReq;
import office.dto.EmployeeResponse;
import office.entity.Employees;


public class EmployeesMapper {

	public static Employees employeeReqToEmployees(EmployeeReq req) {
		Employees emp = new Employees();
		emp.setName(req.getName());
		emp.setPhonenu(req.getPhonenu());
		emp.setLocation(req.getLocation());
		return emp;
	}
	
	public static EmployeeResponse employeesToEmployeeRes(Employees employees) {
		EmployeeResponse empRes=new EmployeeResponse();
		empRes.setId(employees.getId());
		empRes.setName(employees.getName());
		empRes.setPhonenu(employees.getPhonenu());
		empRes.setLocation(employees.getLocation());
		return empRes;
	}

}
