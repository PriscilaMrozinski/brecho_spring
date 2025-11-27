package com.generation.brecho.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.generation.brecho.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
	
	public List<Produto> findAllByDepartamentoContainingIgnoreCase(String nome);
	
	//Containing: like do sql
	//IgnoreCase: ignora maiuscula e minuscula

}
