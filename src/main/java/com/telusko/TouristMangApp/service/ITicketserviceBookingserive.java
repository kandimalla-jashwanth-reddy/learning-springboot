package com.telusko.TouristMangApp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.telusko.TouristMangApp.dao.ITicketRepo;
import com.telusko.TouristMangApp.model.Passenger;

public class ITicketserviceBookingserive implements ITicketookingService {
	@Autowired
	private ITicketRepo repo;

	@Override
	public Passenger registerPassenger(Passenger passenger) {

		return  repo.save(passenger);
	}

	@Override
	public Passenger fetchPassengerDetails(Integer Id) {

		Optional<Passenger> optional= repo.findById(Id);
		
		return optional.get();
	}

}
