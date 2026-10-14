package com.acme.finance.fpna.allocation.estimate;

/** How screens and exports show a allocation estimate. */
public record AllocationEstimateView(
        String codeText,
        String name,
        String limit,
        String batchSize,
        String taxRate,
        String exposure,
        String statusLabel) {}
