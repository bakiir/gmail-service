package com.example.gmail_service.service;

import com.example.gmail_service.model.Mail;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender javaMailSender;

    @Async
    public void sendSimpleMail(Mail mail){
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mail.getTo());
        simpleMailMessage.setSubject(mail.getSubject());
        simpleMailMessage.setText(mail.getBody());

        javaMailSender.send(simpleMailMessage);
    }

    @Async
    public void sendWithAttachment(Mail mail) throws MessagingException{
        for(String adressee: mail.getTo()){
            MimeMessage message = javaMailSender.createMimeMessage();

            MimeMessageHelper messageHelper = new MimeMessageHelper(message, true);
            messageHelper.setFrom("bakr53509@gmail.com");
            messageHelper.setTo(adressee);
            messageHelper.setSubject(mail.getSubject());
            messageHelper.setText(mail.getBody());

            ClassPathResource classPathResource = new ClassPathResource("hello.png");
            messageHelper.addAttachment(Objects.requireNonNull(classPathResource.getFilename()), classPathResource);

            javaMailSender.send(message);

        }
    }
}

