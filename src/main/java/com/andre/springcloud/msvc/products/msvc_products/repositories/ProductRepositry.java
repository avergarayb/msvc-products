package com.andre.springcloud.msvc.products.msvc_products.repositories;

import org.springframework.data.repository.CrudRepository;
import com.andre.springcloud.msvc.products.msvc_products.entities.Product;


public interface ProductRepositry extends CrudRepository<Product, Long> {
    

}
