package com.upiiz.tienda.services;

import com.upiiz.tienda.dto.ProductoDto;
import com.upiiz.tienda.models.Categoria;
import com.upiiz.tienda.models.Producto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductoService {
    private final CategoriaService categoriaService;

    // Datos de ejemplo basados en image_2.png
    private List<Producto> productos = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    public ProductoService(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
        // Inicializar datos de ejemplo enlazando a las categorías existentes
        this.saveProducto(new ProductoDto() {{ setNombre("Raqueta"); setPrecio(450.0); setCategoriaId(2L); }});
        this.saveProducto(new ProductoDto() {{ setNombre("Caminadora"); setPrecio(7500.0); setCategoriaId(2L); }});
        this.saveProducto(new ProductoDto() {{ setNombre("Coca-Cola"); setPrecio(25.0); setCategoriaId(1L); }});
        this.saveProducto(new ProductoDto() {{ setNombre("Cien Años de Soledad"); setPrecio(250.0); setCategoriaId(3L); }});
    }

    public List<Producto> getAllProductos() {
        return productos;
    }

    public Optional<Producto> getProductoById(Long id) {
        return productos.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Optional<Producto> saveProducto(ProductoDto productoDto) {
        Optional<Categoria> categoria = categoriaService.getCategoriaById(productoDto.getCategoriaId());
        if (categoria.isPresent()) {
            Producto nuevo = new Producto(counter.getAndIncrement(), productoDto.getNombre(), productoDto.getPrecio(), categoria.get());
            productos.add(nuevo);
            return Optional.of(nuevo);
        }
        return Optional.empty();
    }

    public Optional<Producto> updateProducto(Long id, ProductoDto productoDto) {
        Optional<Producto> productoOpt = getProductoById(id);
        Optional<Categoria> categoriaOpt = categoriaService.getCategoriaById(productoDto.getCategoriaId());

        if (productoOpt.isPresent() && categoriaOpt.isPresent()) {
            Producto productoActual = productoOpt.get();
            productoActual.setNombre(productoDto.getNombre());
            productoActual.setPrecio(productoDto.getPrecio());
            productoActual.setCategoria(categoriaOpt.get());
            return Optional.of(productoActual);
        }
        return Optional.empty();
    }

    public boolean deleteProducto(Long id) {
        return productos.removeIf(p -> p.getId().equals(id));
    }
}