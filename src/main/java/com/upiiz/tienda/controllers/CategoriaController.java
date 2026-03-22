package com.upiiz.tienda.controllers;

import com.upiiz.tienda.dto.CategoriaDto;
import com.upiiz.tienda.models.Categoria;
import com.upiiz.tienda.services.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // Listado de Categorías (image_6.png)
    @GetMapping
    public String listarCategorias(Model model) {
        model.addAttribute("categorias", categoriaService.getAllCategorias());
        return "listado-categorias";
    }

    // Formulario Agregar (Visto en flujo, similar a productos)
    @GetMapping("/agregar")
    public String mostrarFormularioAgregar(Model model) {
        model.addAttribute("categoriaDto", new CategoriaDto());
        return "formulario-agregar-categoria";
    }

    @PostMapping("/guardar")
    public String guardarCategoria(@ModelAttribute CategoriaDto categoriaDto) {
        categoriaService.saveCategoria(categoriaDto);
        return "redirect:/categorias";
    }

    // Formulario Actualizar (Visto en flujo)
    @GetMapping("/actualizar/{id}")
    public String mostrarFormularioActualizar(@PathVariable Long id, Model model) {
        Optional<Categoria> categoria = categoriaService.getCategoriaById(id);
        if (categoria.isPresent()) {
            model.addAttribute("categoria", categoria.get());
            // Necesitamos pasar el DTO para el binding del formulario
            CategoriaDto dto = new CategoriaDto();
            dto.setNombre(categoria.get().getNombre());
            model.addAttribute("categoriaDto", dto);
            return "formulario-actualizar-categoria";
        }
        return "redirect:/categorias";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarCategoria(@PathVariable Long id, @ModelAttribute CategoriaDto categoriaDto) {
        categoriaService.updateCategoria(id, categoriaDto);
        return "redirect:/categorias";
    }

    // Formulario Eliminar (Confirmación)
    @GetMapping("/eliminar/{id}")
    public String mostrarConfirmacionEliminar(@PathVariable Long id, Model model) {
        Optional<Categoria> categoria = categoriaService.getCategoriaById(id);
        if (categoria.isPresent()) {
            model.addAttribute("categoria", categoria.get());
            return "formulario-eliminar-categoria";
        }
        return "redirect:/categorias";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarCategoria(@PathVariable Long id) {
        categoriaService.deleteCategoria(id);
        return "redirect:/categorias";
    }
}