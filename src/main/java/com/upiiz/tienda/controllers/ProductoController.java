package com.upiiz.tienda.controllers;

import com.upiiz.tienda.dto.ProductoDto;
import com.upiiz.tienda.models.Producto;
import com.upiiz.tienda.services.CategoriaService;
import com.upiiz.tienda.services.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/productos")
public class ProductoController {
    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    public ProductoController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    // Listado de Productos (image_2.png)
    @GetMapping
    public String listarProductos(Model model) {
        model.addAttribute("productos", productoService.getAllProductos());
        return "listado-productos";
    }

    // Formulario Agregar Producto (image_3.png)
    @GetMapping("/agregar")
    public String mostrarFormularioAgregar(Model model) {
        model.addAttribute("productoDto", new ProductoDto());
        // Necesario para poblar el dropdown de categorías
        model.addAttribute("categorias", categoriaService.getAllCategorias());
        return "formulario-agregar-producto";
    }

    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute ProductoDto productoDto) {
        productoService.saveProducto(productoDto);
        return "redirect:/productos";
    }

    // Formulario Actualizar Producto (image_4.png)
    @GetMapping("/actualizar/{id}")
    public String mostrarFormularioActualizar(@PathVariable Long id, Model model) {
        Optional<Producto> producto = productoService.getProductoById(id);
        if (producto.isPresent()) {
            model.addAttribute("producto", producto.get());
            model.addAttribute("categorias", categoriaService.getAllCategorias());

            // Mapear Producto a ProductoDto para el formulario
            ProductoDto dto = new ProductoDto();
            dto.setNombre(producto.get().getNombre());
            dto.setPrecio(producto.get().getPrecio());
            dto.setCategoriaId(producto.get().getCategoria().getId());
            model.addAttribute("productoDto", dto);

            return "formulario-actualizar-producto";
        }
        return "redirect:/productos";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarProducto(@PathVariable Long id, @ModelAttribute ProductoDto productoDto) {
        productoService.updateProducto(id, productoDto);
        return "redirect:/productos";
    }

    // Formulario Eliminar Producto (Confirmación, image_5.png)
    @GetMapping("/eliminar/{id}")
    public String mostrarConfirmacionEliminar(@PathVariable Long id, Model model) {
        Optional<Producto> producto = productoService.getProductoById(id);
        if (producto.isPresent()) {
            model.addAttribute("producto", producto.get());
            // No necesitamos editar, solo mostrar los datos
            return "formulario-eliminar-producto";
        }
        return "redirect:/productos";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        productoService.deleteProducto(id);
        return "redirect:/productos";
    }
}