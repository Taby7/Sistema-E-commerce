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
@Table(name = "TB_CLIENTE")
public class Cliente  implements Serializable{
	
	@jakarta.persistence.Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long Id;
	
	
	@NotBlank(message= "nome do cliente é obrigatório")
	@Column(nullable = false)
	private String nome;
	
	@NotBlank(message= "email do cliente é obrigatório")
	@Column(unique = true,nullable = false)
	private String email;
	
	@NotBlank(message= "telefone do cliente é obrigatório")
	@Column(nullable = false)
	private String telefone;
	
	@NotNull(message= "data de cadastro do cliente é obrigatório")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "cadastro",nullable = false)
	private Date dataCadastro;
	
	@NotBlank(message= "endereço do cliente é obrigatório")
	@Column(nullable = false)
	private String endereco;
	
	public Long getId() {
		return Id;
	}
	public void setId(Long id) {
		Id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public Date getDataCadastro() {
		return dataCadastro;
	}
	public void setDataCadastro(Date dataCadastro) {
		this.dataCadastro = dataCadastro;
	}
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	
	

}
