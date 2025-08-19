package com.andre.springcloud.msvc.products.msvc_products.services;

import java.util.List;
import java.util.Optional;
import com.andre.springcloud.msvc.products.msvc_products.entities.Product;


public interface ProductService {

    List<Product> findAll();
    Optional <Product> findById(Long id);

}
