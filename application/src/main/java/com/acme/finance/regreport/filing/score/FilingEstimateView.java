package com.acme.finance.regreport.filing.score;

/** How screens and exports show a filing estimate. */
public record FilingEstimateView(
        String code,
        String title,
        String reviewer,
        String fiscalPeriod,
        String localeText,
        String summary,
        String quantity,
        String statusLabel) {}
