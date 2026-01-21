package br.edu.ifms.trabalho3.controller;


import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import br.edu.ifms.trabalho3.modelo.Livro;
import br.edu.ifms.trabalho3.repository.LivroRepository;

@Controller
@RequestMapping("/livro")
public class LivroController{
	
	@Autowired
	private LivroRepository livroRepository;
	@GetMapping("/novo")
	public String adicionarLivro(Model model) {
		model.addAttribute("livro", new Livro());
		
		return "/publica-criar-livro";
		
	}
	
	@PostMapping("/salvar")
	public String salvarUsuario(@Valid Livro livro, BindingResult result, 
				RedirectAttributes attributes) {
		if (result.hasErrors()) {
			return "/publica-criar-livro";
		}	
		livroRepository.save(livro);
		attributes.addFlashAttribute("mensagem", "livro salvo com sucesso!");
		return "redirect:/livro/novo";
	}
	
	@GetMapping("/listar")
	public String listarLivros(Model model) {
	    model.addAttribute("livros", livroRepository.findAll());
	    return "/listar-livros";
	}
	
	
	
	
}

