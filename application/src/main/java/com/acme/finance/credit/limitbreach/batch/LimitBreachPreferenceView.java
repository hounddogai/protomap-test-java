package com.acme.finance.credit.limitbreach.batch;

/** How screens and exports show a limit breach preference. */
public record LimitBreachPreferenceView(
        String codeText,
        String name,
        String priority,
        String startsAt,
        String discount,
        String channel,
        String statusLabel) {}
