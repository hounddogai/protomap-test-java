package com.acme.finance.leasing.amortization.amortizationcycle;

/** How screens and exports show a amortization exception. */
public record AmortizationExceptionView(
        String code,
        String label,
        String reviewerText,
        String ledgerCode,
        String minimum,
        String expiresAtText,
        String attempts,
        String createdAt,
        String threshold,
        String quantity,
        String statusLabel) {}
