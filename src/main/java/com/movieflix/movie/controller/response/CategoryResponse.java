package com.movieflix.movie.controller.response;

import lombok.Builder;

@Builder
public record CategoryResponse(Long id, String name) {
}
