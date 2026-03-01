package com.jirapong.blog.controller;

import com.jirapong.blog.domain.dtos.CategoryDto;
import com.jirapong.blog.domain.dtos.CreateCategoryRequest;
import com.jirapong.blog.domain.entities.Category;
import com.jirapong.blog.mappers.CategoryMapper;
import com.jirapong.blog.service.CategoryService;
import com.jirapong.blog.service.impl.CategoryServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping
    public ResponseEntity<List<CategoryDto>> listCategories() {

        // TODO
        List<CategoryDto> categories = categoryService.listCategories()
                .stream().map(categoryMapper::toDto)
                .toList();

        return ResponseEntity.ok(categories);
    }

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(
            @Valid @RequestBody CreateCategoryRequest createCategoryRequest) {

        Category categoryToCreate = categoryMapper.toEntity(createCategoryRequest);

        return null;
    }

}

//            Category cat1 = Category.builder()
//                    .id(UUID.randomUUID())
//                    .name("Technology")
//                    .build();
//
//            Category cat2 = Category.builder()
//                    .id(UUID.randomUUID())
//                    .name("Finance")
//                    .build();
//
//        return ResponseEntity.ok(List.of(cat1, cat2));
//    }

//    @GetMapping
//    public List<Category> getCategories() {
//        return List.of(cat1, cat2);
//    }
//}
