package com.telusko.TouristMangApp.model;

import jakarta.persistence.Entity;

//@Entity
public class Ticket {

	private Integer ticketNumber;
	private String status;
	private double ticketCost;
	 private String name;
	 private String departure;
	 private String arrival;
	 private String dateOfJourney;
	public Integer getTicketNumber() {
		return ticketNumber;
	}
	public void setTicketNumber(Integer ticketNumber) {
		this.ticketNumber = ticketNumber;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public double getTicketCost() {
		return ticketCost;
	}
	public void setTicketCost(double ticketCost) {
		this.ticketCost = ticketCost;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDeparture() {
		return departure;
	}
	public void setDeparture(String departure) {
		this.departure = departure;
	}
	public String getArrival() {
		return arrival;
	}
	public void setArrival(String arrival) {
		this.arrival = arrival;
	}
	public String getDateOfJourney() {
		return dateOfJourney;
	}
	public void setDateOfJourney(String dateOfJourney) {
		this.dateOfJourney = dateOfJourney;
	}
	@Override
	public String toString() {
		return "Ticket [ticketNumber=" + ticketNumber + ", status=" + status + ", ticketCost=" + ticketCost + ", name="
				+ name + ", departure=" + departure + ", avvrival=" + arrival + ", dateOfJourney=" + dateOfJourney
				+ "]";
	}
	public Ticket(Integer ticketNumber, String status, double ticketCost, String name, String departure,
			String arrival, String dateOfJourney) {
		super();
		this.ticketNumber = ticketNumber;
		this.status = status;
		this.ticketCost = ticketCost;
		this.name = name;
		this.departure = departure;
		this.arrival = arrival;
		this.dateOfJourney = dateOfJourney;
	}
	public Ticket() {
		super();
		// TODO Auto-generated constructor stub
	}
	 
	 
	 
}
