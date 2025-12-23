package com.ibm.hotelReservation;

public class Reservation {
	
	private int reservationId;
	private String customerName;
	private int roomNumber;
	private String checkInDate;
	private String checkOutDate;
	
	public Reservation(int reservationId,String customerName,int roomNumber,String checkInDate,String checkOutDate) {
		this.checkInDate = checkInDate;
		this.reservationId = reservationId;
		this.customerName = customerName;
		this.roomNumber = roomNumber;
		this.checkOutDate = checkOutDate;
		
	}

	public int getReservationId() {
		return reservationId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public int getRoomNumber() {
		return roomNumber;
	}

	public String getCheckInDate() {
		return checkInDate;
	}

	public String getCheckOutDate() {
		return checkOutDate;
	}
	
	public String toString() {
		return "Reservation ID: " + reservationId +
				", Customer: " + customerName +
				", Room: " + roomNumber +
				", Check-In: " + checkInDate +
				", Check-Out: " + checkOutDate;
	}
	
}
