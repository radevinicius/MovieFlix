package com.movieflix.movie.controller;
import com.movieflix.movie.controller.request.CategoryRequest;
import com.movieflix.movie.controller.response.CategoryResponse;
import com.movieflix.movie.entity.Category;
import com.movieflix.movie.mapper.CategoryMapper;
import com.movieflix.movie.service.CategoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/movieflix/category")
@AllArgsConstructor

public class CategoryController {

    private CategoryService categoryService;



    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getAllCategories() {
        List<Category> categories = categoryService.listarCategory();
        return ResponseEntity.ok(categories.stream().map(CategoryMapper::toCategoryResponse).toList());

    }

    @PostMapping
    public ResponseEntity<CategoryResponse> saveCategoryPost(@Valid @RequestBody CategoryRequest request) {
        Category newCategory = CategoryMapper.toCategory(request);
        Category savedCategory = categoryService.saveCategory(newCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(CategoryMapper.toCategoryResponse(savedCategory));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getCategoryById(@PathVariable Long id) {
        return categoryService.findById(id).map(category -> ResponseEntity.ok(CategoryMapper.toCategoryResponse(category)))
                        .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        categoryService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}
