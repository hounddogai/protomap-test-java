package com.acme.finance.closeops.periodclose.summary;

/** How screens and exports show a capped period close audit. */
public record CappedPeriodCloseAuditView(
        String codeText,
        String nameText,
        String revision,
        String summaryText,
        String channel,
        String interestRate,
        String active,
        String margin,
        String statusLabel) {}
