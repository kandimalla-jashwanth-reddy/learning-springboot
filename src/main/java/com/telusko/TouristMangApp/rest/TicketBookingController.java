package com.telusko.TouristMangApp.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.TouristMangApp.model.Passenger;
import com.telusko.TouristMangApp.model.Ticket;
import com.telusko.TouristMangApp.service.ITicketookingService;

@RestController
@RequestMapping("/api/book-ticket")
public class TicketBookingController {
	
@Autowired
private ITicketookingService  service;


@PostMapping("/getTicketNumber")
public ResponseEntity<Ticket> registerPassenger(Passenger passenger){
	Passenger pass =service.registerPassenger(passenger);
	
	Ticket tick=new Ticket();
	tick.setTicketNumber(pass.getPid());
	System.out.println(tick);
	return new ResponseEntity<Ticket>(tick, HttpStatus.OK);
	
}

@GetMapping("/getTicket/{ticketNumber")
public ResponseEntity<Ticket> getFullTicketInfo(@PathVariable("ticketNumber") Integer ticketNumber){
	Passenger passenger= service.fetchPassengerDetails(ticketNumber);
	Ticket ticket = new Ticket();
	ticket.setTicketNumber(ticketNumber);
	ticket.setName(passenger.getName());
	ticket.setDeparture(passenger.departure);
	ticket.setArrival(passenger.getArrival());
	ticket.setDateOfJourney(passenger.getDateofJourney());
	ticket.setStatus("confrmed");
	ticket.setTicketCost(444.45);
	return new ResponseEntity<Ticket>(ticket,HttpStatus.OK);
	
}
}
