package com.ecommerce.br.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ecommerce.br.entity.Cliente;
import com.ecommerce.br.entity.ContaPagamento;
import com.ecommerce.br.service.ContaPagamentoService;

@Controller
@RequestMapping("/contapagamento")
public class ContaPagamentoController {
	
	@Autowired
	protected ContaPagamentoService contapagamentoService;
	
	@GetMapping("/form")
	public String home(Model model ) {
		model.addAttribute("contapagamento", new ContaPagamento ());
		return "cadastrarContaPagamento";
	}
	
	@PostMapping("save")
	public String saveContaPagamento(@ModelAttribute ContaPagamento contapagamento, Model model) {
		if(contapagamentoService.existsByNumeroCartao(contapagamento.getNumeroCartao())) {
			model.addAttribute("mesagemErro" , "Conta de pagamento com cartão" + contapagamento.getNumeroCartao() + "já cadastrado");
			return "cadastrarContaPagamento";
		}else {
			contapagamentoService.save(contapagamento);
		}
		model.addAttribute("mesagemSucesso", "Conta de pagamento com cartão " + contapagamento.getNumeroCartao() + "cadastrado com sucesso.");
		return "cadastrarContaPagamento";
	}
	
	@GetMapping("list")
	public String listContaPagamentos(Model model) {
		model.addAttribute("contapagamento", contapagamentoService.findAll());
		return "listarContaPagamento";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteContaPagamento(@PathVariable Long id, Model model) {
		contapagamentoService.deleteById(id);
		model.addAttribute("mensagemSucesso",  "deletado com sucesso!");
		return listContaPagamentos(model);
	}
}
