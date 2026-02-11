package com.example.lookupifscbackend.dto;

import lombok.Builder;

@Builder
public record HealthResponse(String status, String service) {
}
