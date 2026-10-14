package com.acme.finance.taxops.withholding.estimate;

/** How screens and exports show a batched withholding estimate. */
public record BatchedWithholdingEstimateView(
        String code,
        String label,
        String checksum,
        String threshold,
        String capacity,
        String exposure,
        String updatedAtText,
        String interestRate,
        String ceilingText,
        String durationMinutes,
        String statusLabel) {}
