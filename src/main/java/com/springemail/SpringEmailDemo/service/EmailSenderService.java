package com.springemail.SpringEmailDemo.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class EmailSenderService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String toEmail, String subject, String body, String attachmentPath) throws MessagingException {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);// true enables attachment

        helper.setFrom("yashnikam184@gmail.com");
        helper.setTo(toEmail);
        helper.setText(body);
        helper.setSubject(subject);
        helper.setText(body, true); // true allows html

//        Add attachment if path is provided
        if(attachmentPath != null && !attachmentPath.isEmpty()){
            File file = new File(attachmentPath);
            helper.addAttachment(file.getName(),file);
        }



        mailSender.send(mimeMessage);
        System.out.println("Mail send successfully with attachemnt....."+ mimeMessage);

    }
}
