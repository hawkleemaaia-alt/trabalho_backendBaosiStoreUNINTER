package com.baozistore.trabalho_back.repository;

import com.baozistore.trabalho_back.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Aqui o Spring já cria o Salvar, Listar, Buscar por ID e Deletar automaticamente.
}