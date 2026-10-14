package com.acme.finance.leasing.amortization.baseline;

/** How screens and exports show a amortization adjustment. */
public record AmortizationAdjustmentView(
        String codeText,
        String label,
        String category,
        String active,
        String expiresAt,
        String ceiling,
        String taxRate,
        String source,
        String limit,
        String externalRef,
        String currency,
        String statusLabel) {}
