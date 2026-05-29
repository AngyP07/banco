package com.banco.api_banco.services;

public interface BancoService {
    BancoResponseDTO crear(BancoRequestDTO dto);

    List<BancoResponseDTO> listar();

    BancoResponseDTO obtenerPorId(Long id);

    BancoResponseDTO actualizar(Long id, BancoRequestDTO dto);

    void eliminar(Long id);
}
