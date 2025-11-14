package org.example.Servidor.controller;


import org.example.Servidor.entity.*;
import org.example.Servidor.repository.ProductRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.*;


import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@RestController

public class ProductoController {

    final ProductRepository productRepository;

    public ProductoController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    //LISTAR
    @GetMapping(value = {"api/product", ""})
    public List<Product> listaProductos() {
        return productRepository.findAll();
    }

    //OBTENER
    @GetMapping(value = "api/product/{id}")
    public ResponseEntity<HashMap<String, Object>> buscarProducto(@PathVariable("id") String idStr) {


        try {
            int id = Integer.parseInt(idStr);
            Optional<Product> byId = productRepository.findById(id);

            HashMap<String, Object> respuesta = new HashMap<>();

            if (byId.isPresent()) {
                respuesta.put("result", "ok");
                respuesta.put("producto", byId.get());
            } else {
                respuesta.put("result", "no existe");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(respuesta);
            }
            return ResponseEntity.ok(respuesta);
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }


    @DeleteMapping("api/product/{id}")
    public ResponseEntity<HashMap<String, Object>> borrar(@PathVariable("id") int id) {
        HashMap<String, Object> rpta = new HashMap<>();

        try {
            if (productRepository.existsById(id)) {
                productRepository.deleteById(id);
                rpta.put("result", "ok");
                rpta.put("msg", "Producto eliminado correctamente");
                return ResponseEntity.ok(rpta);
            } else {
                rpta.put("result", "error");
                rpta.put("msg", "El producto no existe");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(rpta);
            }
        } catch (DataIntegrityViolationException e) {
            rpta.put("result", "error");
            rpta.put("msg", "No se puede eliminar: el producto está vinculado a una orden");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(rpta);
        }
    }
}