package com.acme.finance.closeops.periodclose.allocation;

/** How screens and exports show a period close preference. */
public record PeriodClosePreferenceView(
        String codeText,
        String label,
        String startsAt,
        String valueDate,
        String fxRate,
        String unitText,
        String limit,
        String amount,
        String entityCode,
        String statusLabel) {}
