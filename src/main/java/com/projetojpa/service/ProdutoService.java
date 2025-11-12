package com.projetojpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetojpa.entity.Produto;
import com.projetojpa.repository.ProdutoRepository;

@Service
public class ProdutoService {

	private final ProdutoRepository produtoRepository;

	@Autowired // avaliação
	public ProdutoService(ProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}

	// Funcionalidade salvar
	public Produto salvarProduto(Produto produto) {
		return produtoRepository.save(produto);
	}

	// Funcionalidade excluir
	public void excluirProduto(Long id) {
		produtoRepository.deleteById(id);
	}

	// Funcionalidade consultar todos
	public List<Produto> getAllProdutos() {
		return produtoRepository.findAll();
	}

	// Funcionalidade consultar um produto
	public Produto getProdutoPorId(Long id) {
		return produtoRepository.findById(id).orElse(null);
	}
}
