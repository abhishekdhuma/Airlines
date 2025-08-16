package com.airlineclone.airlines.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airlineclone.airlines.Model.BookingEntity;

public interface BookingRepository extends JpaRepository<BookingEntity,Long> {

}
