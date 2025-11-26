package com.felipe.gestao_de_ordens_e_servicos.controller;

import com.felipe.gestao_de_ordens_e_servicos.model.OrdemDeServico;
import com.felipe.gestao_de_ordens_e_servicos.service.OrdemDeServicoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ordens")
public class OrdemDeServicoController {

    private final OrdemDeServicoService service;

    public OrdemDeServicoController(OrdemDeServicoService service) {
        this.service = service;
    }

    // Criar
    @PostMapping
    public OrdemDeServico criar(@RequestBody OrdemDeServico ordem) {
        return service.criar(ordem);
    }

    // Listar todos
    @GetMapping
    public List<OrdemDeServico> listar() {
        return service.listarTodos();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public OrdemDeServico buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // Atualizar
    @PutMapping("/{id}")
    public OrdemDeServico atualizar(
            @PathVariable Long id,
            @RequestBody OrdemDeServico ordem
    ) {
        return service.atualizar(id, ordem);
    }

    // Deletar
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
