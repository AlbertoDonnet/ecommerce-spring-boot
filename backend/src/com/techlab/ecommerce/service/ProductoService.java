package com.techlab.ecommerce.service;

import com.techlab.ecommerce.exception.ProductoNoEncontradoException;
import com.techlab.ecommerce.model.Producto;
import com.techlab.ecommerce.util.Validador;

import java.util.ArrayList;
import java.util.List;



public class ProductoService {

    
    private List<Producto> productos = new ArrayList<>();

    
    private static int contadorId = 1;

    // ----------------------------------------------------------------
    // Operaciones del CRUD
    // ----------------------------------------------------------------

    // CREATE: agrega un nuevo producto al catálogo.
    public Producto guardar(Producto p) {
        
        Validador.validarNombre(p.getNombre());
        Validador.validarPrecio(p.getPrecio());
        Validador.validarStock(p.getStock());
        Validador.validarCategoria(p.getCategoria());


        p.setId(contadorId);
        contadorId++;

        productos.add(p);
        return p;
    }

   
    public List<Producto> listarTodos() {
        return productos;
    }

    
    public Producto obtenerPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        throw new ProductoNoEncontradoException("No se encontró un producto con id " + id);
    }

    // UPDATE: actualiza los datos de un producto existente.
   
    public Producto actualizar(int id, Producto datos) {
       
        Producto p = obtenerPorId(id);

        // Validamos los nuevos datos antes de aplicarlos.
        Validador.validarNombre(datos.getNombre());
        Validador.validarPrecio(datos.getPrecio());
        Validador.validarStock(datos.getStock());
        Validador.validarCategoria(datos.getCategoria());

        
        p.setNombre(datos.getNombre());
        p.setPrecio(datos.getPrecio());
        p.setStock(datos.getStock());
        p.setCategoria(datos.getCategoria());

        return p;
    }

    // DELETE: elimina un producto por id.
    public void eliminar(int id) {
        
        Producto p = obtenerPorId(id);
        productos.remove(p);
    }
}
