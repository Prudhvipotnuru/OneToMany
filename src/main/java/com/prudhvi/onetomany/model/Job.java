package com.prudhvi.onetomany.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.TableGenerator;
import lombok.Data;

@Entity
@Data
public class Job {
	@Id
	@TableGenerator(initialValue = 1000)
	@GeneratedValue(strategy = GenerationType.TABLE)
	private Integer jobId;
	private String name;
	
	@OneToMany(mappedBy = "job",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
	private List<Employee> employees;
	
	public String toString() {
		return this.jobId+ " "+this.name;
	}
}
