package dk.zealand.uploadpic.service;

import  dk.zealand.uploadpic.model.Product;
import dk.zealand.uploadpic.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final Path uploadPath = Paths.get("uploads");

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void createProduct(String name, MultipartFile image) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Navn må ikke være tomt");
        }

        if (image == null || image.isEmpty()) {
            throw new IllegalArgumentException("Du skal vælge et billede");
        }

        try {
            Files.createDirectories(uploadPath);

            String originalFilename = image.getOriginalFilename();
            String newFileName = UUID.randomUUID() + "_" + originalFilename;

            Path destination = uploadPath.resolve(newFileName);
            image.transferTo(destination);

            String imagePath = "/uploads/" + newFileName;

            Product product = new Product(name, imagePath);
            productRepository.save(product);

        } catch (IOException e) {
            throw new RuntimeException("Fejl ved upload af billede", e);
        }
    }
}