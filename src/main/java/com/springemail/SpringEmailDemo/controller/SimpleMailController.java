//package com.springemail.SpringEmailDemo.controller;
//
//import com.springemail.SpringEmailDemo.service.SimpleMailService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//
//
//@RestController
//public class SimpleMailController {
//    @Autowired
//    private SimpleMailService simpleMailService;
//
//    @GetMapping("/mail")
//    public void mailSent() {
//        System.out.println("Controller Start...");
//        simpleMailService.sendEmail("hh7693057@gmail.com", "Spring Boot", "MailSentBy Using Spring Boot");
//    }
//}