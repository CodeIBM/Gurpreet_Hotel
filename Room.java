package com.ibm.hotelReservation;

public class Room {
	
	private int roomNumber;
	private String roomType;
	private double price;
	private boolean isAvailable;
	
	public Room(int roomNumber, String roomType, double price) {
		this.roomNumber = roomNumber;
		this.roomType = roomType;
		this.price = price;
		this.isAvailable = true;
	}

	public int getRoomNumber() {
		return roomNumber;
	}
	
	
//USING GETTERS WITHOUT SETTERS IS NORMAL
//	------------------------------------------------------------
//	Example:
//	room.getRoomNumber()
//	You can read the room number, but you should not modify it —
//
//	because it's a fixed property of the room.
//	This is good object‑oriented design:
//	• Getter → allows reading
//	• Setter → allows modifying only when needed

	
	
	
//	public void setRoomNumber(int roomNumber) {
//		this.roomNumber = roomNumber;
//	}

	public String getRoomType() {
		return roomType;
	}

//	public void setRoomType(String roomType) {
//		this.roomType = roomType;
//	}

	public double getPrice() {
		return price;
	}

//	public void setPrice(double price) {
//		this.price = price;
//	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public String toString() {
		return "Room" + roomNumber + "(" + roomType + "),Price:" + price + "Available:" + isAvailable;
		
	}
	
	
	
	
}
