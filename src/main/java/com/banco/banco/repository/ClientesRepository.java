package com.banco.banco.repository;

import com.banco.banco.modelo.Clientes;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<Clientes, Long>
{

}
