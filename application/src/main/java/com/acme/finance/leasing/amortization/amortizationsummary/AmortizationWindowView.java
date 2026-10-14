package com.acme.finance.leasing.amortization.amortizationsummary;

/** How screens and exports show a amortization window. */
public record AmortizationWindowView(
        String codeText,
        String label,
        String windowDays,
        String phone,
        String budget,
        String margin,
        String statusLabel) {}
