package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.EntityClass.Category;
import com.example.demo.Repository.CategoryRepository;

@RestController
@RequestMapping("categories")
public class CategoryController {
	 @Autowired
	    private CategoryRepository categoryRepository;

	    @PostMapping
	    public Category createCategory(@RequestBody Category category) {
	        return categoryRepository.save(category);
	    }

	    @GetMapping
	    public List<Category> getAllCategories() {
	        return categoryRepository.findAll();
	    }
}
