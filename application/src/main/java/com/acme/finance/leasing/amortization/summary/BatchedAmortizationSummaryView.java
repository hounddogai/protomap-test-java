package com.acme.finance.leasing.amortization.summary;

/** How screens and exports show a batched amortization summary. */
public record BatchedAmortizationSummaryView(
        String codeText,
        String label,
        String valueDate,
        String attempts,
        String country,
        String statusLabel) {}
