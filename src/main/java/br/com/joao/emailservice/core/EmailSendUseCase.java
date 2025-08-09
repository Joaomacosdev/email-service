package br.com.joao.emailservice.core;

public interface EmailSendUseCase {

    void sendEmail(String to, String subject, String body);
}
