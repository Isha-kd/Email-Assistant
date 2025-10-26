package com.email.writer.app;

import lombok.Data;
@Data
public class EmailRequest {
    private String emailContent;
    private String tone;
    String getTone(){
        return tone;
    }
    String getEmailContent(){
        return emailContent;
    }
}
