package com.felipe.gestao_de_ordens_e_servicos.service;

import com.felipe.gestao_de_ordens_e_servicos.model.OrdemDeServico;
import com.felipe.gestao_de_ordens_e_servicos.repository.OrdemDeServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdemDeServicoService {

    private final OrdemDeServicoRepository repository;

    public OrdemDeServicoService(OrdemDeServicoRepository repository) {
        this.repository = repository;
    }

    // Criar (Salvar)
    public OrdemDeServico criar(OrdemDeServico ordem) {
        return repository.save(ordem);
    }

    // Listar todos
    public List<OrdemDeServico> listarTodos() {
        return repository.findAll();
    }

    // Buscar por ID
    public OrdemDeServico buscarPorId(Long id) {
        return repository.findById(id)
                .orElse(null);
    }

    // Atualizar
    public OrdemDeServico atualizar(Long id, OrdemDeServico dadosAtualizados) {
        OrdemDeServico existente = buscarPorId(id);

        if (existente == null) return null;

        existente.setTitulo(dadosAtualizados.getTitulo());
        existente.setDescricao(dadosAtualizados.getDescricao());
        existente.setStatus(dadosAtualizados.getStatus());
        existente.setPrioridade(dadosAtualizados.getPrioridade());
        existente.setResponsavel(dadosAtualizados.getResponsavel());

        return repository.save(existente);
    }

    // Deletar
    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
