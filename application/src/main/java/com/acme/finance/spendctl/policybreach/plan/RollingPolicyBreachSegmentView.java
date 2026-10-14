package com.acme.finance.spendctl.policybreach.plan;

/** How screens and exports show a rolling policy breach segment. */
public record RollingPolicyBreachSegmentView(
        String codeText,
        String labelText,
        String entityCode,
        String expiresAt,
        String country,
        String ledgerCode,
        String channel,
        String statusLabel) {}
