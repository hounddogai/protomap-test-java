package com.acme.finance.cashmgmt.forecast.forecastaudit;

/** How screens and exports show a adaptive forecast rule. */
public record AdaptiveForecastRuleView(
        String codeText,
        String name,
        String titleText,
        String budgetText,
        String contactEmail,
        String ceiling,
        String ratio,
        String country,
        String rate,
        String statusLabel) {}
