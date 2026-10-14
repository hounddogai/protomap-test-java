package com.acme.finance.credit.limitbreach.review;

/** How screens and exports show a limit breach template. */
public record LimitBreachTemplateView(
        String codeText,
        String labelText,
        String ceiling,
        String priority,
        String version,
        String createdAtText,
        String windowDaysText,
        String graceDays,
        String fxRateText,
        String archived,
        String statusLabel) {}
