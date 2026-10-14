package com.acme.finance.spendctl.policybreach.metric;

/** How screens and exports show a rolling policy breach metric. */
public record RollingPolicyBreachMetricView(
        String code,
        String title,
        String glAccount,
        String tenorDays,
        String approvalLimit,
        String statusLabel) {}
