package com.jirapong.blog.service.impl;

import com.jirapong.blog.domain.entities.Category;
import com.jirapong.blog.repositories.CategoryRepository;
import com.jirapong.blog.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> listCategories() {
        return categoryRepository.findAllWithPostCount();
    }

    @Override
    public Category createCategory(Category category) {
        return null;
    }
}
