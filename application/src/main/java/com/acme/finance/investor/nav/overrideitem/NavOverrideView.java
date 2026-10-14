package com.acme.finance.investor.nav.overrideitem;

/** How screens and exports show a nav override. */
public record NavOverrideView(
        String codeText,
        String label,
        String threshold,
        String priority,
        String region,
        String weight,
        String ledgerCode,
        String summary,
        String notes,
        String country,
        String revision,
        String statusLabel) {}
