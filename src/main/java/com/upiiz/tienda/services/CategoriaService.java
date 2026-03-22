package com.upiiz.tienda.services;

import com.upiiz.tienda.dto.CategoriaDto;
import com.upiiz.tienda.models.Categoria;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CategoriaService {
    // Datos de ejemplo basados en image_6.png
    private List<Categoria> categorias = new ArrayList<>(List.of(
            new Categoria(1L, "Bebidas"),
            new Categoria(2L, "Deportes"),
            new Categoria(3L, "Cultura"),
            new Categoria(4L, "Videojuegos")
    ));
    private final AtomicLong counter = new AtomicLong(5); // Siguiente ID

    public List<Categoria> getAllCategorias() {
        return categorias;
    }

    public Optional<Categoria> getCategoriaById(Long id) {
        return categorias.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public Categoria saveCategoria(CategoriaDto categoriaDto) {
        Categoria nueva = new Categoria(counter.getAndIncrement(), categoriaDto.getNombre());
        categorias.add(nueva);
        return nueva;
    }

    public Optional<Categoria> updateCategoria(Long id, CategoriaDto categoriaDto) {
        return getCategoriaById(id).map(categoriaActual -> {
            categoriaActual.setNombre(categoriaDto.getNombre());
            return categoriaActual;
        });
    }

    public boolean deleteCategoria(Long id) {
        return categorias.removeIf(c -> c.getId().equals(id));
    }
}