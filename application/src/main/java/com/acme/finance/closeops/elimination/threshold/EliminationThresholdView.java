package com.acme.finance.closeops.elimination.threshold;

/** How screens and exports show a elimination threshold. */
public record EliminationThresholdView(
        String code,
        String name,
        String phone,
        String quantityText,
        String startsAt,
        String costText,
        String weight,
        String statusLabel) {}
