package com.generation.brecho.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.generation.brecho.model.Categoria;
import com.generation.brecho.repository.CategoriaRepository;

import jakarta.validation.Valid;



@RestController
@RequestMapping("/categorias")
@CrossOrigin(origins = "*", allowedHeaders = "*") // Aceita quais endereços: exemplo * aceita todas as origens
public class CategoriaController {
	
	//Injeção de dependencia: para criar consultas nas tabelas
	@Autowired
	private CategoriaRepository categoriaRepository;
	
	
	//Buscar tudo
	@GetMapping
	public ResponseEntity<List<Categoria>> getAll(){
		return ResponseEntity.ok(categoriaRepository.findAll());
	}
	
	//Buscar pelo ID
	@GetMapping ("/{id}")
	public ResponseEntity<Categoria> getById(@PathVariable Long id){
		return categoriaRepository.findById(id)
				.map(resposta -> ResponseEntity.ok(resposta))
				.orElse(ResponseEntity.notFound().build());
	}
	
	
	// Buscar pelo departamento
	@GetMapping("/departamento/{departamento}")
	public ResponseEntity<List<Categoria>> getByDepartamento(@PathVariable String departamento){
	    return ResponseEntity.ok(categoriaRepository.findAllByDepartamentoContainingIgnoreCase(departamento));
	}
	
	
	//Criar
	@PostMapping
	public ResponseEntity<Categoria> post(@RequestBody @Valid Categoria categoria){
		categoria.setId(null);
		return ResponseEntity.status(HttpStatus.CREATED).body(categoriaRepository.save(categoria));
	}
	
	//@RequestBody: pega a requisição no corpo
	//@Valid: valida os critérios antes de gravar no BD, se errado gera 400 bad request
	

	//Atualizar
	@PutMapping
	public ResponseEntity<Categoria> put(@RequestBody @Valid Categoria categoria){
		
		//Existe ou não o Id:
		if (categoriaRepository.existsById(categoria.getId())) {
			return ResponseEntity.status(HttpStatus.OK).body(categoriaRepository.save(categoria));
		}
		return ResponseEntity.notFound().build();
	}
	
	//Deletar
	@DeleteMapping("{/id}")
	public ResponseEntity<?> delete(@PathVariable Long id){
	    return categoriaRepository.findById(id)
	        .map(resposta -> {
	            categoriaRepository.deleteById(id);
	            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	        })
	        .orElse(ResponseEntity.notFound().build());
	}

	
	

}
