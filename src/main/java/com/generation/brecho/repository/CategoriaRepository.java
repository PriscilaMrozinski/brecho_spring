package com.generation.brecho.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.brecho.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
	
	public List<Categoria> findAllByDepartamentoContainingIgnoreCase(String departamento);
	
	//Containing: like do sql
	//IgnoreCase: ignora maiuscula e minuscula

}
