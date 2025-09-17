package com.rentflix.filme_service.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rentflix.filme_service.entities.Filme;
import com.rentflix.filme_service.exceptions.BadRequestAlertException;
import com.rentflix.filme_service.repositories.FilmeRepository;
import com.rentflix.filme_service.service.FilmeService;

import jakarta.persistence.EntityNotFoundException;


@Service
public class FilmeServiceImpl implements FilmeService {

	@Autowired
	private FilmeRepository filmeRepository ;

	@Override
	public Filme findById(Long id) {
		Optional<Filme> filme = filmeRepository.findById(id);
		return filme
				.orElseThrow(() -> new BadRequestAlertException("Filme não encontrado", "filme", "movienotfound"));
		
	}

	@Override
	public List<Filme> findByName(String name) {
		List<Filme> filme = filmeRepository.findByTitle(name);
		
		if(filme.isEmpty()) {
			throw new BadRequestAlertException("Filme não encontrado", "filme", "titlenotfound");
		}

			return filme;
	}
	
	@Override
	public Filme criarFilme(Filme filme) {
		Filme filmeResposta=new Filme();
		
		if ((!filme.getTitle().isEmpty()
			    &&filme.getAno() != null
			    && filme.getQuantidadeEstoque() != null
			    && !filme.getGenero().isEmpty()
			    && !filme.getSinopse().isEmpty()
			    && !filme.getDiretor().isEmpty()
			    && filme.getClassificacao() != null
			    && filme.getDuracao() != null)) {
			    
			    filmeResposta.setAno(filme.getAno());
			    filmeResposta.setTitle(filme.getTitle());
			    filmeResposta.setGenero(filme.getGenero());
			    filmeResposta.setQuantidadeEstoque(filme.getQuantidadeEstoque());
			    filmeResposta.setSinopse(filme.getSinopse());
			    filmeResposta.setDiretor(filme.getDiretor());
			    filmeResposta.setClassificacao(filme.getClassificacao());
			    filmeResposta.setDuracao(filme.getDuracao());

			    return filmeRepository.save(filmeResposta);
			    }
			    	
		throw new BadRequestAlertException("Dados Incompletos para Filme", "filme", "dadosinvalidos"); 
	}



    @Override
    public Filme salvarFilme(Filme filme) {
        return filmeRepository.save(filme); //  salva alterações (usado no set do novo estoque)
    }
    
    @Override
    public Set<Filme> findByIdList(Set<Long> ids) {
        Set<Filme> filmes = new HashSet<>(filmeRepository.findAllById(ids));

        if (filmes.size() != ids.size()) {
            throw new BadRequestAlertException("Um ou mais filmes não foram encontrados", "filme", "idnotfound");
        }

        return filmes;
    }


	@Override
	public List<Filme> findAll() {
		
		return filmeRepository.findAll();
	}
	
	@Override
	public Void decrescer(Long id) {
	    Filme filme = filmeRepository.findById(id)
	            .orElseThrow(() -> new BadRequestAlertException("Filme não encontrado", "filme", "movienotfound"));

	    filme.setQuantidadeEstoque(filme.getQuantidadeEstoque() - 1);

	    filmeRepository.save(filme);
		return null;
	}

	@Override
	public Void devolver(Long id) {
	    Filme filme = filmeRepository.findById(id)
	            .orElseThrow(() -> new BadRequestAlertException("Filme não encontrado", "filme", "movienotfound"));
	    
	    filme.setQuantidadeEstoque(filme.getQuantidadeEstoque() + 1);
	    
	    filmeRepository.save(filme);
		return null;
	}
	
}
