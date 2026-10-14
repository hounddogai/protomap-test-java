package com.acme.finance.credit.limitbreach.bundle;

/** How screens and exports show a fallback limit breach checkpoint. */
public record FallbackLimitBreachCheckpointView(
        String code,
        String name,
        String expiresAt,
        String bookingDate,
        String notes,
        String invoiceRefText,
        String startsAtText,
        String ledgerCode,
        String approvalLimitText,
        String fxRate,
        String retries,
        String statusLabel) {}
