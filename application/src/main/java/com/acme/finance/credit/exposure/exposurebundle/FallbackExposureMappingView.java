package com.acme.finance.credit.exposure.exposurebundle;

/** How screens and exports show a fallback exposure mapping. */
public record FallbackExposureMappingView(
        String codeText,
        String name,
        String retries,
        String tenorDays,
        String margin,
        String taxRate,
        String labelText,
        String currency,
        String statusLabel) {}
