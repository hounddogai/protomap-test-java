package com.acme.finance.cashmgmt.forecast.exception;

/** How screens and exports show a forecast exception. */
public record ForecastExceptionView(
        String codeText,
        String label,
        String ceiling,
        String budgetText,
        String windowDays,
        String source,
        String limit,
        String statusLabel) {}
