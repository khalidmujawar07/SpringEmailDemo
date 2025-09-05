package com.springemail.SpringEmailDemo.controller;

import com.springemail.SpringEmailDemo.model.EmailRequest;
import com.springemail.SpringEmailDemo.service.EmailSenderService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
public class ManageMail {

    @Autowired
    private EmailSenderService emailSenderService;

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequest request){
        try {
            emailSenderService.sendEmail(
                    request.getTo(),
                    request.getSubject(),
                    request.getBody(),
                    request.getAttachmentPath()
            );
            return ResponseEntity.ok("Email sent to "+ request.getTo());

        }
        catch (MessagingException e){
            return ResponseEntity.status(500).body("Failed to send email: "+e.getMessage());
        }
    }

//Json Format
//{
//    "to": "someone@gmail.com",
//        "subject": "Hello with Attachment",
//        "body": "<h1>This is an HTML Email</h1><p>With attachment support.</p>",
//        "attachmentPath": "C:/Users/YourUsername/Documents/test.pdf"
//}




}
