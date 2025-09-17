package com.rentflix.filme_service.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.rentflix.filme_service.entities.Filme;



@Service
public interface FilmeService {
	Filme findById(Long id);
	List<Filme> findByName(String name);
	Set<Filme> findByIdList(Set<Long> ids);
	Filme criarFilme(Filme filme);
	Filme salvarFilme(Filme filme);
	List<Filme> findAll();
	Void decrescer(Long id);
	Void devolver(Long id);
}
