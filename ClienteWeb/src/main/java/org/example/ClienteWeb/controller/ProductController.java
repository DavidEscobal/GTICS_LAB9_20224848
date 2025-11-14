package org.example.ClienteWeb.controller;

import org.example.ClienteWeb.dao.ProductoDao;
import org.example.ClienteWeb.entity.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping(value = "/product")
public class ProductController {

    final ProductoDao productoDao;

    public ProductController(ProductoDao productoDao) {
        this.productoDao = productoDao;
    }

    @GetMapping({"/list", "", "/"})
    public String listarProductos(Model model) {
        try {
            model.addAttribute("listaProductos", productoDao.listar());
            model.addAttribute("mensaje", "Productos cargados exitosamente");
            model.addAttribute("error", null);
        } catch (Exception e) {
            model.addAttribute("listaProductos", java.util.Collections.emptyList());
            model.addAttribute("error", "Error al cargar productos: " + e.getMessage());
            model.addAttribute("mensaje", null);
        }
        return "product/list";
    }

    @GetMapping("/buscar")
    public String buscarProductoPorId(@RequestParam("id") int id, Model model) {
        try {
            Product productoEncontrado = productoDao.buscarPorId(id);

            if (productoEncontrado != null) {
                model.addAttribute("productoBuscado", productoEncontrado);
                model.addAttribute("mensajeBusqueda", "Producto encontrado exitosamente");
                model.addAttribute("errorBusqueda", null);
            } else {
                model.addAttribute("productoBuscado", null);
                model.addAttribute("errorBusqueda", "No se encontró ningún producto con ID: " + id);
                model.addAttribute("mensajeBusqueda", null);
            }

        } catch (Exception e) {
            model.addAttribute("productoBuscado", null);
            model.addAttribute("errorBusqueda", "Error al buscar el producto: " + e.getMessage());
            model.addAttribute("mensajeBusqueda", null);
        }

        // Siempre cargar la lista completa
        try {
            model.addAttribute("listaProductos", productoDao.listar());
        } catch (Exception e) {
            model.addAttribute("listaProductos", java.util.Collections.emptyList());
            model.addAttribute("error", "Error al cargar lista de productos: " + e.getMessage());
        }

        return "product/list";
    }
}