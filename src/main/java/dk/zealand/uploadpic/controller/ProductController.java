package dk.zealand.uploadpic.controller;

import dk.zealand.uploadpic.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products/create")
    public String showCreateForm() {
        return "index";
    }

    @PostMapping("/products/create")
    public String createProduct(@RequestParam String name,
                                @RequestParam("image") MultipartFile image) {
        productService.createProduct(name, image);
        return "redirect:/products/create";
    }
}