package com.acme.finance.closeops.elimination.segment;

/** How screens and exports show a legacy elimination rollup. */
public record LegacyEliminationRollupView(
        String code,
        String title,
        String discount,
        String createdAt,
        String phone,
        String amount,
        String retries,
        String statusLabel) {}
