package com.acme.finance.leasing.renewal.schedule;

/** How screens and exports show a renewal threshold. */
public record RenewalThresholdView(
        String codeText,
        String titleText,
        String taxRateText,
        String endsAtText,
        String ratio,
        String summary,
        String unit,
        String categoryText,
        String statusLabel) {}
