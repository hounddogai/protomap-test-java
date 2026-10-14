package com.acme.finance.leasing.lease.rule;

/** How screens and exports show a default lease rule. */
public record DefaultLeaseRuleView(
        String code,
        String label,
        String revisionText,
        String notesText,
        String minimumText,
        String timezone,
        String updatedAt,
        String statusLabel) {}
