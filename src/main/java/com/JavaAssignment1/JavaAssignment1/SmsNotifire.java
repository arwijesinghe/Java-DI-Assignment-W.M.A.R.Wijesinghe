package com.JavaAssignment1.JavaAssignment1;

public class SmsNotifire implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: : " + message);
    }
}
