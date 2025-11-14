package org.example.ClienteWeb.dao;

import org.example.ClienteWeb.entity.Product;
import org.example.ClienteWeb.entity.ProductDto;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Component
public class ProductoDao {

    private final RestTemplate restTemplate;

    public ProductoDao(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplate = restTemplateBuilder
                .basicAuthentication("david@gmail.com", "20224848")
                .build();
    }

    public List<Product> listar() {
        try {
            ResponseEntity<Product[]> response = restTemplate.getForEntity(
                    "http://localhost:8080/api/product", Product[].class);
            return Arrays.asList(response.getBody());
        } catch (Exception e) {
            throw new RuntimeException("Error al listar productos: " + e.getMessage(), e);
        }
    }

    public Product buscarPorId(int id) {
        try {
            ResponseEntity<Product> response = restTemplate.getForEntity(
                    "http://localhost:8080/api/product/" + id, Product.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                return response.getBody();
            }
            return null;

        } catch (HttpClientErrorException.NotFound e) {
            return null;
        } catch (Exception e) {
            throw new RuntimeException("Error al buscar producto con ID: " + id, e);
        }
    }
}