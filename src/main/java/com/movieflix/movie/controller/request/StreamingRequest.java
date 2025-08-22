package com.movieflix.movie.controller.request;

import lombok.Builder;

@Builder
public record StreamingRequest(String name) {
}
