package com.acme.finance.closeops.reconciliation.plan;

/** How screens and exports show a reconciliation plan. */
public record ReconciliationPlanView(
        String code,
        String name,
        String visible,
        String channelText,
        String weightText,
        String countryText,
        String approvalLimit,
        String reviewer,
        String startsAt,
        String pinned,
        String windowDays,
        String statusLabel) {}
