package com.acme.finance.leasing.amortization.rule;

/** How screens and exports show a fallback amortization mapping. */
public record FallbackAmortizationMappingView(
        String code,
        String label,
        String bookingDate,
        String unit,
        String endsAt,
        String pinned,
        String margin,
        String priority,
        String revision,
        String expiresAt,
        String statusLabel) {}
