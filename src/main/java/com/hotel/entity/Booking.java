package com.hotel.entity;

import java.util.Date;

public class Booking {
    private User user;
    private Room room;
    private Date checkIn;
    private Date checkOut;
    private int totalPrice;

    public Booking(User user, Room room, Date checkIn, Date checkOut, int totalPrice) {
        this.user = user;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
    }

    // Getters
    public User getUser() { return user; }
    public Room getRoom() { return room; }
    public Date getCheckIn() { return checkIn; }
    public Date getCheckOut() { return checkOut; }
    public int getTotalPrice() { return totalPrice; }
}
