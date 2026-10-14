package com.acme.finance.revrec.performanceobligation.allocation;

/** How screens and exports show a batched performance obligation exception. */
public record BatchedPerformanceObligationExceptionView(
        String codeText,
        String nameText,
        String versionText,
        String budget,
        String bookingDateText,
        String createdAtText,
        String fxRate,
        String statusLabel) {}
