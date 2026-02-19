package com.projetoBiblioteca.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoBiblioteca.entities.Fornecedor;
import com.projetoBiblioteca.services.FornecedorService;

@RestController
@RequestMapping ("/fornecedor")
public class FornecedorController {
	 @Autowired
	    private FornecedorService fornecedorService;

	    // Construtor
	    public FornecedorController(FornecedorService fornecedorService) {
	        this.fornecedorService = fornecedorService;
	    }

	    // Buscar fornecedor por ID
	    @GetMapping("/{id}")
	    public ResponseEntity<Fornecedor> buscarFornecedorId(@PathVariable Long id) {
	        Fornecedor fornecedor = fornecedorService.buscarFornecedorPorId(id);
	        if (fornecedor != null) {
	            return ResponseEntity.ok(fornecedor);
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }

	    // Buscar todos 
	    @GetMapping("/")
	    public ResponseEntity<List<Fornecedor>> buscarTodosFornecedores() {
	        List<Fornecedor> fornecedores = fornecedorService.buscarTodosFornecedores();
	        return ResponseEntity.ok(fornecedores);
	    }

	    // Salvar
	    @PostMapping("/")
	    public ResponseEntity<Fornecedor> salvarFornecedor(@RequestBody Fornecedor fornecedor) {
	        Fornecedor saveFornecedor = fornecedorService.salvarFornecedor(fornecedor);
	        return ResponseEntity.status(HttpStatus.CREATED).body(saveFornecedor);
	    }

	    // Atualizar 
	    @PutMapping("/{id}")
	    public ResponseEntity<Fornecedor> atualizarFornecedor(@PathVariable Long id, @RequestBody Fornecedor fornecedor) {
	        Fornecedor atualizaFornecedor = fornecedorService.atualizarFornecedor(id, fornecedor);
	        if (atualizaFornecedor != null) {
	            return ResponseEntity.ok(atualizaFornecedor);
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }

	    // Apagar 
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Fornecedor> apagarFornecedor(@PathVariable Long id) {
	        boolean apagou = fornecedorService.apagarFornecedor(id);
	        if (apagou) {
	            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	        } else {
	            return ResponseEntity.notFound().build();
	        }
	    }
	}

