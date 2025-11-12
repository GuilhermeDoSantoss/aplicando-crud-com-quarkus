package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.dto.ProductDTO;
import org.acme.entity.Product;
import org.acme.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class ProductService {

    @Inject
    ProductRepository repository;

    public List<ProductDTO> getAllProducts() {
        List<ProductDTO> products = new ArrayList<>();
        repository.findAll().stream().forEach(item -> {
            products.add(mapProductEntityToDTO(item));
        });

        return products;
    }

    public void createNewProduct(ProductDTO product) {
        repository.persist(mapProductDTOToEntity(product));
    }

    public void changeProduct(Long id, ProductDTO productDTO) {

        Product product = repository.findById(id);

        product.setName(product.getName());
        product.setCategory(product.getCategory());
        product.setModel(product.getModel());
        product.setDescription(product.getDescription());
        product.setPrice(product.getPrice());

        repository.persist(product);
    }

    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }

    private ProductDTO mapProductEntityToDTO(Product product) {

        ProductDTO productEntity = new ProductDTO();

        product.setName(product.getName());
        product.setDescription(product.getDescription());
        product.setCategory(product.getCategory());
        product.setModel(product.getModel());
        product.setPrice(product.getPrice());

        return productEntity;
    }

    private Product mapProductDTOToEntity(ProductDTO productDTO) {

        Product product = new Product();

        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setCategory(productDTO.getCategory());
        product.setModel(productDTO.getModel());
        product.setPrice(productDTO.getPrice());

        return product;

    }
}
