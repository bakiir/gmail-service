package com.example.gmail_service.model;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Mail {
    private String[] to;
    private String subject;
    private String body;
}
