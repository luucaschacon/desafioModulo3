package com.devsuperior.desafiomodulo3.dto;

import java.time.LocalDate;

import com.devsuperior.desafiomodulo3.entities.Client;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

public class ClientDTO {

	private Long id;
	
	@Size(min= 3, max= 80, message = "Nome precisa ter de 3 a 80 caracteres")
	@NotBlank(message = "É obrigatório informar o nome")
	private String name;
	
	@NotBlank(message = "É obrigatório informar o CPF")
	private String cpf;
	
	@NotNull(message = "É obrigatório informar a renda")
	private Double income;
	
	@NotNull(message = "Data de nascimento é obrigatória")
	@Past(message = "Data de nascimento deve estar no passado")
	private LocalDate birthDate;
	
	@NotNull(message = "É obrigatório preencher a quantidade de filhos")
	@Min(value = 0, message = "Quantidade de filhos não pode ser negativa")
	private Integer children;

	public ClientDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
		this.id = id;
		this.name = name;
		this.cpf = cpf;
		this.income = income;
		this.birthDate = birthDate;
		this.children = children;
	}
	
	public ClientDTO(Client entity) {
		id = entity.getId();
		name = entity.getName();
		cpf = entity.getCpf();
		income = entity.getIncome();
		birthDate = entity.getBirthDate();
		children = entity.getChildren();
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getCpf() {
		return cpf;
	}

	public Double getIncome() {
		return income;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public Integer getChildren() {
		return children;
	}
	
}
