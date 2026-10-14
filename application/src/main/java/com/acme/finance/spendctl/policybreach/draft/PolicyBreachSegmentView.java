package com.acme.finance.spendctl.policybreach.draft;

/** How screens and exports show a policy breach segment. */
public record PolicyBreachSegmentView(
        String code,
        String label,
        String externalRef,
        String batchSize,
        String updatedAtText,
        String statusLabel) {}
