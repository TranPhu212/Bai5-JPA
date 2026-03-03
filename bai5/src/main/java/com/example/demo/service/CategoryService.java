package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRespository;
    public List<Category> getAllCategories() {
        return categoryRespository.findAll();
    }
    public void saveCategory(Category category) {
        categoryRespository.save(category);
    }
    public Category getCategoryById(Integer id) {
        return categoryRespository.findById(id).orElse(null);
    }
    public void deleteCategory(Integer id) {
        categoryRespository.deleteById(id);
    }
}
