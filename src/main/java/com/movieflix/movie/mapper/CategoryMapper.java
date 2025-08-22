package com.movieflix.movie.mapper;

import com.movieflix.movie.controller.request.CategoryRequest;
import com.movieflix.movie.controller.response.CategoryResponse;
import com.movieflix.movie.controller.response.StreamingResponse;
import com.movieflix.movie.entity.Category;
import com.movieflix.movie.entity.Streaming;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {
    public static Category toCategory(CategoryRequest categoryRequest){
        return Category
                .builder()
                .name(categoryRequest.name())
                .build();
    }

    public static CategoryResponse toCategoryResponse(Category category){
        return CategoryResponse
                .builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }

}
