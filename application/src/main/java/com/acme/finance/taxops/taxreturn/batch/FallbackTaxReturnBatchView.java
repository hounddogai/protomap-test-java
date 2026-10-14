package com.acme.finance.taxops.taxreturn.batch;

/** How screens and exports show a fallback tax return batch. */
public record FallbackTaxReturnBatchView(
        String code,
        String title,
        String discount,
        String description,
        String exposure,
        String endsAt,
        String ratio,
        String expiresAt,
        String tenorDays,
        String statusLabel) {}
