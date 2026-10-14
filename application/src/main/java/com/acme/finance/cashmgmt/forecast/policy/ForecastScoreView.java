package com.acme.finance.cashmgmt.forecast.policy;

/** How screens and exports show a forecast score. */
public record ForecastScoreView(
        String codeText,
        String name,
        String startsAt,
        String fiscalPeriod,
        String phone,
        String ceilingText,
        String summary,
        String reviewerText,
        String activeText,
        String windowDaysText,
        String glAccount,
        String statusLabel) {}
