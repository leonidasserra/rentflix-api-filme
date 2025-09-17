package com.rentflix.filme_service.repositories;


import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.rentflix.filme_service.entities.Filme;



@Repository
public interface FilmeRepository extends JpaRepository<Filme,Long> {
	
	@Query("SELECT f FROM Filme f WHERE LOWER(f.title) LIKE LOWER(CONCAT('%', :title, '%'))")
	List<Filme> findByTitle(String title);
}


