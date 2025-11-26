package com.felipe.gestao_de_ordens_e_servicos.repository;

import com.felipe.gestao_de_ordens_e_servicos.model.OrdemDeServico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdemDeServicoRepository extends JpaRepository<OrdemDeServico, Long> {
}
