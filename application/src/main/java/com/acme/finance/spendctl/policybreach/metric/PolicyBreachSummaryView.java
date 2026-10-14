package com.acme.finance.spendctl.policybreach.metric;

/** How screens and exports show a policy breach summary. */
public record PolicyBreachSummaryView(
        String code,
        String title,
        String windowDays,
        String thresholdText,
        String durationMinutes,
        String statusLabel) {}
