package com.JavaAssignment1.JavaAssignment1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaAssignment1Application {

	public static void main(String[] args) {
        SpringApplication.run(JavaAssignment1Application.class, args);
        Student newStudent = new Student();

        System.out.println();
        Notifier forEmail=new EmailNotifire();
        AleartService emailAllert= new AleartService(forEmail);
        emailAllert.AlertUser("System Update Available!");

        Notifier forSms = new  SmsNotifire();
        AleartService smsAllert= new AleartService(forSms);
        smsAllert.AlertUser("System Update Available!");


	}

}
