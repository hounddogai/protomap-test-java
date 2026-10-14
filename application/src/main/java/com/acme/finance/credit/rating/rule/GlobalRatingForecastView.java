package com.acme.finance.credit.rating.rule;

/** How screens and exports show a global rating forecast. */
public record GlobalRatingForecastView(
        String codeText,
        String label,
        String unit,
        String cost,
        String fxRateText,
        String region,
        String descriptionText,
        String ratioText,
        String sourceText,
        String attemptsText,
        String statusLabel) {}
