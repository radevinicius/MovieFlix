package com.movieflix.movie.controller.response;

import lombok.Builder;

@Builder
public record StreamingResponse(Long id, String name) {
}
