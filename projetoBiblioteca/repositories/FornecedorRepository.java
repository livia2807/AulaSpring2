package com.projetoBiblioteca.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoBiblioteca.entities.Fornecedor;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {

}
