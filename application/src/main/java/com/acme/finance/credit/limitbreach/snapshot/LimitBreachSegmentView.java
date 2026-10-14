package com.acme.finance.credit.limitbreach.snapshot;

/** How screens and exports show a limit breach segment. */
public record LimitBreachSegmentView(
        String code,
        String name,
        String batchSizeText,
        String tenorDaysText,
        String reviewer,
        String statusLabel) {}
