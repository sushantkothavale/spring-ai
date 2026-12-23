package com.learning.ai.dto;

public record ChatApiResponse(
        String answer,
        String model
) {
}