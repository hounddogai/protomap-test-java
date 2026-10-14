package com.acme.finance.cashmgmt.pool.rule;

/** How screens and exports show a pending pool rule. */
public record PendingPoolRuleView(
        String code,
        String name,
        String channel,
        String fxRate,
        String summaryText,
        String windowDays,
        String budget,
        String revision,
        String createdAtText,
        String durationMinutes,
        String floorValue,
        String statusLabel) {}
