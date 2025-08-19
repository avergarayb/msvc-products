package com.andre.springcloud.msvc.products.msvc_products.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.andre.springcloud.msvc.products.msvc_products.entities.Product;
import com.andre.springcloud.msvc.products.msvc_products.repositories.ProductRepositry;

@Service
public class ProductServiceJPA implements ProductService {

    @Autowired
    final private ProductRepositry repositry;
    final private  Environment environment;

    public ProductServiceJPA(ProductRepositry repositry, Environment environment) {
        this.repositry = repositry;
        this.environment = environment;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return ((List<Product>) repositry.findAll()).stream().map(product -> {
            product.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
            return product;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findById(Long id) {
        return repositry.findById(id).map(product -> {
            product.setPort(Integer.parseInt(environment.getProperty("local.server.port")));
            return product;
        });
    }

    

}
