package com.acme.finance.credit.limitbreach.breachbundle;

/** How screens and exports show a seasonal limit breach segment. */
public record SeasonalLimitBreachSegmentView(
        String codeText,
        String label,
        String segment,
        String durationMinutes,
        String costText,
        String summary,
        String windowDays,
        String statusLabel) {}
