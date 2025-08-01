package com.example.gmail_service.controller;

import com.example.gmail_service.model.Mail;
import com.example.gmail_service.service.EmailService;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MailController {
    private final EmailService emailService;

    @PostMapping("/simple")
    public void sendSimple(@RequestBody Mail mail){
        emailService.sendSimpleMail(mail);
    }

    @PostMapping("/atachment")
    public void sendWithAttachment(@RequestBody Mail mail) throws MessagingException {
        emailService.sendWithAttachment(mail);
    }
}
