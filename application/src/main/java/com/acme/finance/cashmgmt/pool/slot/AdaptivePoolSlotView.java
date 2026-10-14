package com.acme.finance.cashmgmt.pool.slot;

/** How screens and exports show a adaptive pool slot. */
public record AdaptivePoolSlotView(
        String code,
        String name,
        String label,
        String scoreText,
        String quantityText,
        String budget,
        String fiscalPeriodText,
        String statusLabel) {}
