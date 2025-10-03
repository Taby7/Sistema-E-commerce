package com.ecommerce.br.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ecommerce.br.entity.Pedido;
import com.ecommerce.br.service.PedidoService;

@Controller
@RequestMapping("/pedido")
public class PedidoController {
	
	@Autowired
	protected PedidoService pedidoService;
	
	@GetMapping("/form")
	public String home(Model model ) {
		model.addAttribute("pedido", new Pedido ());
		return "cadastrarPedido";
	}
	
	@PostMapping("save")
	public String savePedido(@ModelAttribute Pedido pedido, Model model) {
		if(pedidoService.existsById(pedido.getId())) {
			model.addAttribute("mesagemErro" , "pedido" + pedido.getId() + "já cadastrado");
			return "cadastrarpedido";
		}else {
			pedidoService.save(pedido);
		}
		model.addAttribute("mesagemSucesso", "pedido " + pedido.getId() + "cadastrado com sucesso.");
		return "cadastrarPedido";
	}
	@GetMapping("list")
	public String listPedidos(Model model) {
		model.addAttribute("pedidos", pedidoService.findAll());
		return "listarPedido";
	}
	@GetMapping("/delete/{id}")
	public String deletePedido(@PathVariable Long id, Model model) {
		pedidoService.deleteById(id);
		model.addAttribute("mensagemSucesso",  "deletado com sucesso!");
		return listPedidos(model);
	}
	
	

}
