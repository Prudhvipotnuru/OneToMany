package com.prudhvi.onetomany;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.prudhvi.onetomany.model.Employee;
import com.prudhvi.onetomany.model.Job;
import com.prudhvi.onetomany.repos.EmpRepo;
import com.prudhvi.onetomany.repos.JobRepo;

@SpringBootApplication
public class AssociationMappingApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(AssociationMappingApplication.class, args);
		JobRepo jobRepo = context.getBean(JobRepo.class);
		EmpRepo repo = context.getBean(EmpRepo.class);
		
//		Job job =new Job();
//		job.setName("ASE");
//		
//		Employee emp=new Employee();
//		emp.setName("prudhvi");
//		emp.setSalary(25000.0);
//		emp.setJob(job);
//		
//		Employee emp2=new Employee();
//		emp2.setName("vishnu");
//		emp2.setSalary(40000.0);
//		emp2.setJob(job);
//		
//		job.setEmployees(Arrays.asList(emp,emp2));
//		
//		jobRepo.save(job);
		
		Job job = jobRepo.findById(1001).get();
		System.out.println(job);
	}

}
