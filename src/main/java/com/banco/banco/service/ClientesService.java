package com.banco.banco.service;

import com.banco.banco.modelo.Clientes;
import com.banco.banco.repository.ClientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ClientesService
{
    @Autowired
    private ClientesRepository clientesRepository;

    @GetMapping("/vista/clientes")
    public String mostrarClientes(Model model) {
        model.addAttribute("clientes", clientesRepository.findAll());
        return "clientes"; // Vista url
    }

    @GetMapping("/vistaR/form")
    public String formulario(Model model) {
        model.addAttribute("rol", new Clientes()); // Objeto vacío para el formulario
        // Envía los programas
        return "clientesForm"; // Vista del formulario para crear
    }

    @PostMapping("/vistaR/guardar")
    public String guardar(@ModelAttribute Clientes clientes, RedirectAttributes ra) {
        clientesRepository.save(clientes);
        ra.addFlashAttribute("mensaje", "cliinte guardado exitosamente");
        return "redirect:/vista/clientes"; // Redirige al listado
    }
    @GetMapping("/vistaR/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Clientes clientes = clientesRepository.findById(id).orElse(null);
        model.addAttribute("rol", clientes);
        return "clientesForm"; // Usa la misma vista que para crear
    }
    @PostMapping("/vistaR/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        clientesRepository.deleteById(id);
        ra.addFlashAttribute("mensaje", "Clientes eliminado exitosamente");
        return "redirect:/vista/clientes";
    }
}
