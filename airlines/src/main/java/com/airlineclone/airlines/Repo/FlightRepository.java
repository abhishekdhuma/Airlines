package com.airlineclone.airlines.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airlineclone.airlines.Model.FlightEntity;

public interface FlightRepository extends JpaRepository<FlightEntity, Long> 
 {

	

}
