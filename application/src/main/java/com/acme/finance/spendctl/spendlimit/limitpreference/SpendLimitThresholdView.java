package com.acme.finance.spendctl.spendlimit.limitpreference;

/** How screens and exports show a spend limit threshold. */
public record SpendLimitThresholdView(
        String code,
        String label,
        String updatedAt,
        String capacityText,
        String maximum,
        String fxRate,
        String ownerIdText,
        String sequence,
        String statusLabel) {}
