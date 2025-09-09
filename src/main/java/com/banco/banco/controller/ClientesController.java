package com.banco.banco.controller;

import com.banco.banco.modelo.Clientes;
import com.banco.banco.repository.ClientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClientesController
{
    @Autowired
    private ClientesRepository clientesRepository;

    @GetMapping
    public List<Clientes> getAll()
    {
        return clientesRepository.findAll();
    }

    @GetMapping("/{id}")
    public Clientes getById(@PathVariable Long id)
    {
        return clientesRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Clientes create(@RequestBody Clientes clientes) {
        return clientesRepository.save(clientes); // Guarda un nuevo producto
    }

    @PutMapping("/{id}")
    public Clientes update(@PathVariable Long id, @RequestBody Clientes clientes) {
        clientes.setId(id);
        return clientesRepository.save(clientes); // Actualiza producto existente
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        clientesRepository.deleteById(id); // Elimina el producto
    }
}
