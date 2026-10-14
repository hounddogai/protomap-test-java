package com.acme.finance.closeops.consolidation.bundle;

/** How screens and exports show a consolidation variance. */
public record ConsolidationVarianceView(
        String code,
        String labelText,
        String updatedAtText,
        String rate,
        String startsAt,
        String marginText,
        String statusLabel) {}
