package br.edu.ifms.trabalho3.controller;


import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import br.edu.ifms.trabalho3.modelo.Cliente;
import br.edu.ifms.trabalho3.repository.ClienteRepository;

@Controller
@RequestMapping("/cliente")
public class ClienteController {
	@Autowired
	private ClienteRepository clienteRepository;
	@GetMapping("/novo")
	public String adicionarUsuario(Model model) {
		model.addAttribute("cliente", new Cliente());
		return "/publica-criar-cliente";
	}
	
	@PostMapping("/salvar")
	public String salvarUsuario(@Valid Cliente cliente, BindingResult result, 
				RedirectAttributes attributes) {
		if (result.hasErrors()) {
			return "/publica-criar-cliente";
		}	
		clienteRepository.save(cliente);
		attributes.addFlashAttribute("mensagem", "cliente salvo com sucesso!");
		return "redirect:/cliente/novo";
	}
	
	@GetMapping("/listar")
	public String listarClientes(Model model) {
	    model.addAttribute("clientes", clienteRepository.findAll());
	    return "/listar-clientes";
	}
	
	
}