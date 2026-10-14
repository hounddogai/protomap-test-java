package com.acme.finance.regreport.filing.metric;

/** How screens and exports show a filing budget. */
public record FilingBudgetView(
        String code,
        String titleText,
        String threshold,
        String timezoneText,
        String discount,
        String statusLabel) {}
