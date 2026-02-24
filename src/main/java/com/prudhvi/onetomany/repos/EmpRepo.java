package com.prudhvi.onetomany.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prudhvi.onetomany.model.Employee;

public interface EmpRepo extends JpaRepository<Employee, Integer>{

}
