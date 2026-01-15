package com.banco.api.email.mapper;

import com.banco.api.email.dto.EmailDTO;
import com.banco.api.email.entity.Email;

public final class EmailMapper {

    public Email toEntity(EmailDTO dados) {
         Email email = Email.builder()
                .destinatario(dados.destinatario())
                .tituloEmail(dados.tituloEmail())
                .conteudoEmail(dados.conteudoEmail())
                .build();

         return email;
    }
}
