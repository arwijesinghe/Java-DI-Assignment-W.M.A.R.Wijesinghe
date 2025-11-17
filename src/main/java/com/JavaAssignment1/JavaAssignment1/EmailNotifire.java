package com.JavaAssignment1.JavaAssignment1;

public class EmailNotifire implements Notifier {

    @Override
    public void send(String message) {
        System.out.println("Sending Email: " + message);
    }
}
