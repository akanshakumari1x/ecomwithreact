package com.example.sb_ecom.service;

import com.example.sb_ecom.model.Product;
import com.example.sb_ecom.payload.ProductDTO;
import com.example.sb_ecom.payload.ProductResponse;

public interface ProductService {
    ProductDTO addProduct(Long categoryId, Product product);

    ProductResponse getAllProducts();

    ProductResponse searchByCategory(Long categoryId);

    ProductResponse searchProductByKeyword(String categoryId);

    ProductDTO updateProduct(Long productId, Product product);
}
