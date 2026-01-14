package com.banco.api.email.entity;

import com.banco.api.email.enums.StatusEmail;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Builder
@Document(collection = "emails")
public class Email {

    @Id
    private String idEmail;
    private String tituloEmail;
    private LocalDateTime dataMensagem;
    private String conteudoEmail;
    private String destinatario;
    private StatusEmail status;
}
