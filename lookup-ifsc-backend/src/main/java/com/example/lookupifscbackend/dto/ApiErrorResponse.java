package com.example.lookupifscbackend.dto;

import java.time.Instant;
import lombok.Builder;

@Builder
public record ApiErrorResponse(
        int status,
        String message,
        Instant timestamp,
        String path
) {
}
