package com.acme.finance.fpna.allocation.manifest;

/** How screens and exports show a primary allocation exception. */
public record PrimaryAllocationExceptionView(
        String code,
        String name,
        String entityCode,
        String score,
        String amount,
        String durationMinutes,
        String source,
        String createdAt,
        String limit,
        String statusLabel) {}
