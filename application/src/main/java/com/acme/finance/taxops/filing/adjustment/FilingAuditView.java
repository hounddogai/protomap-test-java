package com.acme.finance.taxops.filing.adjustment;

/** How screens and exports show a filing audit. */
public record FilingAuditView(
        String code,
        String titleText,
        String glAccountText,
        String notes,
        String priority,
        String statusLabel) {}
