package com.banco.api_banco.dto;

public record BancoResponse(
        Long id,
        String nombre,
        String codigo,
        Boolean activo
) {
}
