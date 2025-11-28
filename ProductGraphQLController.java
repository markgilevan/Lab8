package com.evan.Lab_7.controller;

import com.evan.Lab_7.product;
import com.evan.Lab_7.productservice;
import org.springframework.GraphQL.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import java.util.List;
import java.util.Optional;

@Controller
public class ProductGraphQLController {

    private final productservice productService;

    public ProductGraphQLController(productservice productService) {
        this.productService = productService;
    }

    @QueryMapping
    public List<product> getAllProducts() {
        return productservice.getAllproducts();
    }

    @QueryMapping
    public product getProductById(@Argument Long id) {
        Optional<product> product = productService.getProductById(id);
        return product.orElse(null);
    }

    @MutationMapping
    public Product createProduct(@Argument ProductInput input) {
        Product product = new product();
        product.setName(input.name());
        product.setPrice(input.price());
        return productservice.createProduct(product);
    }

    @MutationMapping
    public product updateProduct(@Argument Long id, @Argument UpdateProductInput input) {
        Product productDetails = new Product();
        productDetails.setName(input.name());
        productDetails.setPrice(input.price());

        Optional<Product> updatedProduct = productService.updateProduct(id, productDetails);
        return updatedProduct.orElse(null);
    }

    @MutationMapping
    public Boolean deleteProduct(@Argument Long id) {
        return productService.deleteProduct(id);
    }

    // Record classes for GraphQL input types
    public record ProductInput(String name, Double price) {}

    public record UpdateProductInput(String name, Double price) {}
}
