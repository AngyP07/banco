package com.banco.api_banco.dto;

public record BancoRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String nombre,

        @NotBlank(message = "El código es obligatorio")
        String codigo
) {
}
