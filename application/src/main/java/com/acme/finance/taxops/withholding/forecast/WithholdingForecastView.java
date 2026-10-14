package com.acme.finance.taxops.withholding.forecast;

/** How screens and exports show a withholding forecast. */
public record WithholdingForecastView(
        String codeText,
        String titleText,
        String valueDate,
        String reviewer,
        String segment,
        String revisionText,
        String tenorDaysText,
        String interestRate,
        String statusLabel) {}
