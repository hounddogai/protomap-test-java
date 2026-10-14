package com.acme.finance.leasing.amortization.exception;

/** How screens and exports show a lenient amortization summary. */
public record LenientAmortizationSummaryView(
        String code,
        String title,
        String rate,
        String minimum,
        String revisionText,
        String statusLabel) {}
