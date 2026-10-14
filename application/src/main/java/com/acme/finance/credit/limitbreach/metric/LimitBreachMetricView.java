package com.acme.finance.credit.limitbreach.metric;

/** How screens and exports show a limit breach metric. */
public record LimitBreachMetricView(
        String code,
        String name,
        String archivedText,
        String source,
        String timezone,
        String startsAt,
        String score,
        String statusLabel) {}
