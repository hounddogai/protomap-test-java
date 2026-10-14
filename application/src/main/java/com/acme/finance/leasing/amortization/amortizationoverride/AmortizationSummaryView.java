package com.acme.finance.leasing.amortization.amortizationoverride;

/** How screens and exports show a amortization summary. */
public record AmortizationSummaryView(
        String code,
        String label,
        String active,
        String categoryText,
        String glAccount,
        String amountText,
        String createdAt,
        String unit,
        String pinned,
        String statusLabel) {}
