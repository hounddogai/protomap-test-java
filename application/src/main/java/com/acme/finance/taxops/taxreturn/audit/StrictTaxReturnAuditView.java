package com.acme.finance.taxops.taxreturn.audit;

/** How screens and exports show a strict tax return audit. */
public record StrictTaxReturnAuditView(
        String code,
        String titleText,
        String label,
        String timezone,
        String pinned,
        String description,
        String amount,
        String statusLabel) {}
