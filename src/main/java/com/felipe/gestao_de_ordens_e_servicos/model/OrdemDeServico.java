package com.felipe.gestao_de_ordens_e_servicos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ordens_servico")
public class OrdemDeServico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descricao;
    private String status;
    private String prioridade;
    private String responsavel;

    // Getters e Setters

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }

    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public String getPrioridade() { return prioridade; }

    public void setPrioridade(String prioridade) { this.prioridade = prioridade; }

    public String getResponsavel() { return responsavel; }

    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
}
