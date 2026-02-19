package com.projetoBiblioteca.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoBiblioteca.entities.Fornecedor;
import com.projetoBiblioteca.repositories.FornecedorRepository;

@Service
public class FornecedorService {
	final private FornecedorRepository fornecedorRepository;

	public FornecedorService(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    // Buscar todos
    public List<Fornecedor> buscarTodosFornecedores() {
        return fornecedorRepository.findAll();
    }

    // Buscar fornecedor por ID
    public Fornecedor buscarFornecedorPorId(Long id) {
        Optional<Fornecedor> fornecedor = fornecedorRepository.findById(id);
        return fornecedor.orElse(null);
    }

    // Salvar
    public Fornecedor salvarFornecedor(Fornecedor fornecedor) {
        return fornecedorRepository.save(fornecedor);
    }

    // Atualizar 
    public Fornecedor atualizarFornecedor(Long id, Fornecedor fornecedorAtualizado) {
        Optional<Fornecedor> fornecedorExistente = fornecedorRepository.findById(id);
        if(fornecedorExistente.isPresent()) {
            fornecedorAtualizado.setId(id);
            return fornecedorRepository.save(fornecedorAtualizado);
        } else {
            return null;
        }
    }

    // Apagar 
    public Boolean apagarFornecedor(Long id) {
        Optional<Fornecedor> fornecedorExistente = fornecedorRepository.findById(id);
        if(fornecedorExistente.isPresent()) {
            fornecedorRepository.deleteById(id);
            return true;
        }
        return false;
    }
	
}


