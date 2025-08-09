package br.com.joao.emailservice.application;

import br.com.joao.emailservice.adapters.EmailSenderGateway;
import br.com.joao.emailservice.core.EmailSendUseCase;
import org.springframework.stereotype.Service;

@Service
public class EmailSenderService implements EmailSendUseCase {

    private final EmailSenderGateway emailSenderGateway;

    public EmailSenderService(EmailSenderGateway emailSenderGateway) {
        this.emailSenderGateway = emailSenderGateway;
    }

    @Override
    public void sendEmail(String to, String subject, String body) {
        this.emailSenderGateway.sendEmail(to, subject, body);
    }
}
