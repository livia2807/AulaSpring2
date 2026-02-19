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

import com.projetoBiblioteca.entities.Usuario;
import com.projetoBiblioteca.services.UsuarioService;


@RestController
@RequestMapping ("/usuario")
public class UsuarioController {
	
	@Autowired
    private UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarUsuarioId(@PathVariable Long id) {
        Usuario usuario = usuarioService.buscarUsuarioPorId(id);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/")
    public ResponseEntity<List<Usuario>> buscarTodosUsuarios() {
        List<Usuario> usuario = usuarioService.buscarTodosUusarios();
        return ResponseEntity.ok(usuario);
    }

 
    @PostMapping("/")
    public ResponseEntity<Usuario> salvaUsuario(@RequestBody Usuario usuario) {
        Usuario saveUsuario = usuarioService.salvarUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveUsuario);
    }
    
 
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> alteraUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
        Usuario atualizaUsuario = usuarioService.atualizarUsuario(id, usuario);
        if (atualizaUsuario != null) {
            return ResponseEntity.ok(atualizaUsuario);
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
    
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Usuario> apagaLivro(@PathVariable Long id) {
        boolean apagaLivro = usuarioService.apagarUsuario(id);
        if (apagaLivro) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
}
