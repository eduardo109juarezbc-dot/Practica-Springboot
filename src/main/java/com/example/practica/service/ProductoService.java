package com.example.practica.service;

import com.example.practica.dto.ProductoDto;
import com.example.practica.model.Producto;
import com.example.practica.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }


    public List<Producto> findAll() {
        return repository.findAll();
    }

    public Optional<Producto> findById(Long id) {
        return repository.findById(id);
    }


    public Producto save(ProductoDto dto) {
        if (dto.getPrecio() == null || dto.getPrecio() < 500) {
            throw new IllegalArgumentException(
                    "No se puede registrar un producto con precio menor a 500 pesos. Precio ingresado: " + dto.getPrecio()
            );
        }

        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());

        return repository.save(producto);
    }


    public Producto update(Long id, ProductoDto dto) {
        Producto existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));


        if (dto.getPrecio() != null && dto.getPrecio() < 500) {
            throw new IllegalArgumentException(
                    "No se puede actualizar con precio menor a 500 pesos. Precio ingresado: " + dto.getPrecio()
            );
        }


        if (dto.getNombre() != null) {
            existente.setNombre(dto.getNombre());
        }
        if (dto.getPrecio() != null) {
            existente.setPrecio(dto.getPrecio());
        }

        return repository.save(existente);
    }

    // Eliminar por ID
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}