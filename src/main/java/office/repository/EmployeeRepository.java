package office.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import office.dto.EmployeeReq;
import office.entity.Employees;

@Repository
public interface EmployeeRepository extends JpaRepository<Employees, Integer>{

	Optional<Employees> findByPhonenu(String phonenu);

}
