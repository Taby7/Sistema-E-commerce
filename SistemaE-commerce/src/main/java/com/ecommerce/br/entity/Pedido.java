package com.ecommerce.br.entity;

import java.io.Serializable;
import java.sql.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "TB_PEDIDO")
public class Pedido implements Serializable {
	
	@jakarta.persistence.Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long Id;
	
	@NotNull(message= "data de validade do cartão é obrigatório")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "validade",nullable = false)
	private Date dataPedido;
	
	@NotBlank(message = "status do pedido é obrigatório.Exemplo: em processamento, enviado,entregue,cancelado")
	@Column(nullable = false)
	private String status;
	
	@Column(nullable = false)
	private Double valorTotal;
	
	@Column(nullable = false)
	private String listaPedido;

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public Date getDataPedido() {
		return dataPedido;
	}

	public void setDataPedido(Date dataPedido) {
		this.dataPedido = dataPedido;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Double getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(Double valorTotal) {
		this.valorTotal = valorTotal;
	}

	public String getListaPedido() {
		return listaPedido;
	}

	public void setListaPedido(String listaPedido) {
		this.listaPedido = listaPedido;
	}

}
