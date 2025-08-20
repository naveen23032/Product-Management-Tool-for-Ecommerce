package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.EntityClass.Category;
import com.example.demo.EntityClass.ProductClass;
import com.example.demo.Repository.CategoryRepository;
import com.example.demo.Repository.ProductRepository;
@Service
public class ProductService {
	@Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;
    
    // this method is used to create a product!!!!
    public ProductClass createProduct(ProductClass product) {
        Optional<Category> category = categoryRepository.findById(product.getCategory().getId());
        if (category.isPresent()) {
            product.setCategory(category.get());
            return productRepository.save(product);
        }
        throw new IllegalArgumentException("Category not found");
    }
    // this method is used to get product by id!!!
    public ProductClass getProductById(Long id) {
    	Optional<ProductClass> o=productRepository.findById(id);
        return o.isPresent()?o.get():null;
    }
    
    //this method is used to get all the product details!!!!
    public List<ProductClass> getAllProducts() {
        return productRepository.findAll();
    }
    //this method is used to create category !!!!
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }
}
