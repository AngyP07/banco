package com.banco.api_banco.controllers;

public class BancoController {
    @RestController
    @RequestMapping("/api/bancos")
    @RequiredArgsConstructor
    public class BancoController {

        private final BancoService service;

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public BancoResponseDTO crear(
                @Valid @RequestBody BancoRequestDTO dto
        ) {

            return service.crear(dto);
        }

        @GetMapping
        public List<BancoResponseDTO> listar() {

            return service.listar();
        }

        @GetMapping("/{id}")
        public BancoResponseDTO obtenerPorId(
                @PathVariable Long id
        ) {

            return service.obtenerPorId(id);
        }

        @PutMapping("/{id}")
        public BancoResponseDTO actualizar(
                @PathVariable Long id,
                @Valid @RequestBody BancoRequestDTO dto
        ) {

            return service.actualizar(id, dto);
        }

        @DeleteMapping("/{id}")
        @ResponseStatus(HttpStatus.NO_CONTENT)
        public void eliminar(
                @PathVariable Long id
        ) {

            service.eliminar(id);
        }

}
