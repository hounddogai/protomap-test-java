package com.acme.finance.credit.limitbreach.recorditem;

/** How screens and exports show a limit breach profile. */
public record LimitBreachProfileView(
        String code,
        String name,
        String endsAt,
        String fxRate,
        String valueDate,
        String notesText,
        String currency,
        String summary,
        String reviewer,
        String statusLabel) {}
