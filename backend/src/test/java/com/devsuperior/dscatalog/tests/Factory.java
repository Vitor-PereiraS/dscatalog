package com.devsuperior.dscatalog.tests;

import com.devsuperior.dscatalog.dto.ProductDTO;
import com.devsuperior.dscatalog.endities.Category;
import com.devsuperior.dscatalog.endities.Product;

import java.time.Instant;

public class Factory {
    public static Product createProduct() {
       Product product = new Product(1L, "phone", "Good phone", 800.00, "https://img.com/img.png", Instant.parse("2020-10-20T03:00:00Z"));
       product.getCategories().add(createCategory());
        return product;
    }
    public static ProductDTO creacreateProductDTO() {
        return new ProductDTO(createProduct(), createProduct().getCategories());
    }

    public static Category createCategory() {
        return new Category(1L, "Electronics");
    }
}
