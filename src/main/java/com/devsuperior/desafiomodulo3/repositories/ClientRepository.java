package com.devsuperior.desafiomodulo3.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsuperior.desafiomodulo3.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
