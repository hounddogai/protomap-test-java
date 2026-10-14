package com.acme.finance.taxops.filing.variance;

/** How screens and exports show a rolling filing variance. */
public record RollingFilingVarianceView(
        String codeText,
        String label,
        String budget,
        String startsAt,
        String description,
        String costCenter,
        String titleText,
        String statusLabel) {}
