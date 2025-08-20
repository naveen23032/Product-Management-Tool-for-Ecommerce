package com.example.demo.Controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.EntityClass.ProductClass;
import com.example.demo.Service.ProductService;

@RestController
@RequestMapping("products")
public class ProductController {
	@Autowired
	private ProductService productService;
	 @PostMapping
	    public String createProduct(@RequestBody ProductClass product) {
	         productService.createProduct(product);
	        return "Product Created";
	    }
	 @GetMapping("/{id}")
	    public ProductClass getProduct(@PathVariable Long id) {
	        return productService.getProductById(id);
	    }
	 @GetMapping
	    public List<ProductClass> getAllProducts() {
	        return productService.getAllProducts();
	    }


}
