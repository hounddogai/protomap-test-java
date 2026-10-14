package com.acme.finance.closeops.periodclose.closerule;

/** How screens and exports show a capped period close rule. */
public record CappedPeriodCloseRuleView(
        String code,
        String label,
        String ownerIdText,
        String versionText,
        String notes,
        String costCenter,
        String sequence,
        String principal,
        String glAccount,
        String fiscalPeriod,
        String reviewerText,
        String statusLabel) {}
