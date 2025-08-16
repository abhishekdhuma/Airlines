package com.airlineclone.airlines.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.airlineclone.airlines.Model.BookingEntity;
import com.airlineclone.airlines.Model.FlightEntity;
import com.airlineclone.airlines.Model.PassengerEntity;
import com.airlineclone.airlines.Repo.BookingRepository;
import com.airlineclone.airlines.Repo.FlightRepository;
import com.airlineclone.airlines.Repo.PassengerRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepo;

    @Autowired
    private FlightRepository flightRepo;

    @Autowired
    private PassengerRepository passengerRepo;

    @Transactional
    public BookingEntity bookFlight(Long flightId, PassengerEntity passenger) {
        FlightEntity flight = flightRepo.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found with ID: " + flightId));

        if (flight.getSeatsAvailable() <= 0) {
            throw new RuntimeException("No seats available for flight ID: " + flightId);
        }

        passengerRepo.save(passenger); // Save passenger

        BookingEntity booking = new BookingEntity();
        booking.setFlight(flight);
        booking.setPassenger(passenger);
        booking.setStatus("BOOKED");

        bookingRepo.save(booking);

        flight.setSeatsAvailable(flight.getSeatsAvailable() - 1);
        flightRepo.save(flight); // Save updated flight

        return booking;
    }
}
