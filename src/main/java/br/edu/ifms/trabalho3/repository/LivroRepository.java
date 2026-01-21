package br.edu.ifms.trabalho3.repository;


import org.springframework.data.jpa.repository.JpaRepository;


import br.edu.ifms.trabalho3.modelo.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long>{
	
	
}