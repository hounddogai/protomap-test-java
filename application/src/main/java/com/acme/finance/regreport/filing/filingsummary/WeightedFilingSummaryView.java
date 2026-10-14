package com.acme.finance.regreport.filing.filingsummary;

/** How screens and exports show a weighted filing summary. */
public record WeightedFilingSummaryView(
        String codeText,
        String title,
        String externalRefText,
        String country,
        String quantityText,
        String statusLabel) {}
