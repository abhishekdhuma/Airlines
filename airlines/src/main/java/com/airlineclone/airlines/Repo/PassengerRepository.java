package com.airlineclone.airlines.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airlineclone.airlines.Model.PassengerEntity;

public interface PassengerRepository extends JpaRepository<PassengerEntity, Long> {

}
