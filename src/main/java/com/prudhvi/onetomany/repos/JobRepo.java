package com.prudhvi.onetomany.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prudhvi.onetomany.model.Job;

public interface JobRepo extends JpaRepository<Job, Integer>{

}
