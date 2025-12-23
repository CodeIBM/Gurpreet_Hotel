package com.ibm.hotelReservation;
import java.util.*;
public class HotelManager {
	
	private List<Room>rooms = new ArrayList<Room>();
	private Map<Integer,Reservation>reservations = new HashMap<Integer, Reservation>();
	private int reservationCounter = 1;
	//Add a room to the hotel
	
	public void addRoom(Room room) {
		rooms.add(room);
		
	}
	//View all available rooms
	
	public List<Room>getAvailableRooms(){
		List<Room>available = new ArrayList<>();
		
		for(Room room : rooms) {
			if(room.isAvailable()) {
				available.add(room);
			}
		}
		return available;
		
		
	}
	
	// Book a room
	public Reservation bookRoom(String customerName, int roomNumber,
	String checkIn, String checkOut) {
	for (Room room : rooms) {
	if (room.getRoomNumber() == roomNumber) {
	if (!room.isAvailable()) {
	return null; // already booked
	}
	// mark room as unavailable
	room.setAvailable(false);
	// create reservation object
	Reservation reservation =
	new Reservation(reservationCounter, customerName, roomNumber, checkIn, checkOut);
	reservations.put(reservationCounter, reservation);
	reservationCounter++; // increment for next booking
	return reservation;
	}
	}
	return null; // room does not exist
	}
	// Cancel a reservation
	public boolean cancelReservation(int reservationId) {
	Reservation removed = reservations.remove(reservationId);
	if (removed != null) {
	// make room available again
	for (Room room : rooms) {
	if (room.getRoomNumber() == removed.getRoomNumber()) {
	room.setAvailable(true);
	break;
	}
	}
	return true;
	}
	return false; // reservation not found
	}
	// View all reservations
	public void showAllReservations() {
	for (Reservation r : reservations.values()) {
	System.out.println(r);
	}
	
}
}
