package com.acme.finance.closeops.elimination.quota;

/** How screens and exports show a elimination digest. */
public record EliminationDigestView(
        String code,
        String nameText,
        String endsAt,
        String marginText,
        String currency,
        String title,
        String taxRate,
        String durationMinutes,
        String archived,
        String discountText,
        String revision,
        String statusLabel) {}
