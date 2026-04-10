package gbgroups.com.ems_backend.repository;

import gbgroups.com.ems_backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface EmployeeRepo extends JpaRepository<Employee, Long>

{

}
