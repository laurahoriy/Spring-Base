package com.projetojpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetojpa.entity.Cliente;
import com.projetojpa.repository.ClienteRepository;

@Service
public class ClienteService {

	private final ClienteRepository clienteRepository;

	@Autowired // avaliação
	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	// Funcionalidade salvar
	public Cliente salvarProduto(Cliente cliente) {
		return clienteRepository.save(cliente);
	}

	// Funcionalidade excluir
	public void excluirCliente(Long id) {
		clienteRepository.deleteById(id);
	}

	// Funcionalidade consultar todos
	public List<Cliente> getAllClientes() {
		return clienteRepository.findAll();
	}

	// Funcionalidade consultar um produto
	public Cliente getClientePorId(Long id) {
		return clienteRepository.findById(id).orElse(null);
	}
}
