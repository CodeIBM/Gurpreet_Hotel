package com.ibm.hotelReservation;
import java.util.*;
public class HotelApp {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		HotelManager manager = new HotelManager();
		
		// Adding some sample rooms (optional)
		manager.addRoom(new Room(101, "Single", 1200));
		manager.addRoom(new Room(102, "Double", 1800));
		manager.addRoom(new Room(201, "Suite", 3500));
		
		while (true) {
			System.out.println("\n====== Hotel Reservation System ======");
			System.out.println("1. View Available Rooms");
			System.out.println("2. Book Room");
			System.out.println("3. Cancel Reservation");
			System.out.println("4. View All Reservations");
			System.out.println("5. Exit");
			System.out.print("Select an option: ");
			int choice = sc.nextInt();
			sc.nextLine(); // consume newline
			switch (choice) {
			case 1:
			System.out.println("\nAvailable Rooms:");
			for (Room room : manager.getAvailableRooms()) {
			System.out.println(room);
			}
			break;
			case 2:
			System.out.print("Enter your name: ");
			String name = sc.nextLine();
			System.out.print("Enter room number: ");
			int roomNo = sc.nextInt();
			sc.nextLine();
			System.out.print("Enter check-in date: ");
			String checkIn = sc.nextLine();
			System.out.print("Enter check-out date: ");
			String checkOut = sc.nextLine();
			Reservation r = manager.bookRoom(name, roomNo, checkIn, checkOut);
			if (r != null)
			System.out.println("Booking Successful: " + r);
			else
			System.out.println("Booking failed. Room may be unavailable or does not exist.");
			break;
			case 3:
			System.out.print("Enter reservation ID to cancel: ");
			int id = sc.nextInt();
			if (manager.cancelReservation(id))
			System.out.println("Reservation cancelled.");
			else
			System.out.println("Invalid reservation ID.");
			break;
			case 4:
			System.out.println("\nAll Reservations:");
			manager.showAllReservations();
			break;
			case 5:
			System.out.println("Thank you! Exiting...");
			sc.close();
			return;
			default:
			System.out.println("Invalid choice! Try again.");
		
	}

		}
	}
}
