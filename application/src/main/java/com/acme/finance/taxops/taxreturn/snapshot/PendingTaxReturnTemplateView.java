package com.acme.finance.taxops.taxreturn.snapshot;

/** How screens and exports show a pending tax return template. */
public record PendingTaxReturnTemplateView(
        String code,
        String titleText,
        String limit,
        String weightText,
        String updatedAt,
        String statusLabel) {}
