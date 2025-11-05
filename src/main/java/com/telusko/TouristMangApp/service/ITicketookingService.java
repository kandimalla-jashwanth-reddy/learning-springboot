package com.telusko.TouristMangApp.service;

import com.telusko.TouristMangApp.model.Passenger;

public interface ITicketookingService {
	
	public Passenger registerPassenger(Passenger passenger);
	public Passenger fetchPassengerDetails(Integer Id);

}
