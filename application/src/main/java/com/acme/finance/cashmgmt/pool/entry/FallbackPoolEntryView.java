package com.acme.finance.cashmgmt.pool.entry;

/** How screens and exports show a fallback pool entry. */
public record FallbackPoolEntryView(
        String codeText,
        String label,
        String thresholdText,
        String interestRate,
        String segment,
        String principal,
        String discountText,
        String statusLabel) {}
