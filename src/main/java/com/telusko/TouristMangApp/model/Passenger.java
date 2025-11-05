package com.telusko.TouristMangApp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Passenger {
	@Id
	private Integer pid;
	private String name;
	public String departure;
	private String arrival;
	private String dateofJourney;
	public Integer getPid() {
		return pid;
	}
	public void setPid(Integer pid) {
		this.pid = pid;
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
	public String getDateofJourney() {
		return dateofJourney;
	}
	public void setDateofJourney(String dateofJourney) {
		this.dateofJourney = dateofJourney;
	}
	@Override
	public String toString() {
		return "Passenger [pid=" + pid + ", name=" + name + ", departure=" + departure + ", arrival=" + arrival
				+ ", dateofJourney=" + dateofJourney + "]";
	}
	public Passenger(Integer pid, String name, String departure, String arrival, String dateofJourney) {
		super();
		this.pid = pid;
		this.name = name;
		this.departure = departure;
		this.arrival = arrival;
		this.dateofJourney = dateofJourney;
	}
	public Passenger() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
