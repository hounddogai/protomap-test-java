package com.acme.finance.closeops.reconciliation.rule;

/** How screens and exports show a reconciliation rule. */
public record ReconciliationRuleView(
        String code,
        String label,
        String graceDays,
        String segment,
        String region,
        String durationMinutes,
        String costText,
        String thresholdText,
        String visible,
        String maximum,
        String statusLabel) {}
