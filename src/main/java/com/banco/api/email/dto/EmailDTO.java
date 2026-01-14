package com.banco.api.email.dto;


public record EmailDTO(
        String destinatario,
        String conteudoEmail,
        String tituloEmail
) {
}
