package com.acme.finance.cashmgmt.pool.threshold;

/** How screens and exports show a seasonal pool threshold. */
public record SeasonalPoolThresholdView(
        String code,
        String nameText,
        String revisionText,
        String discount,
        String unit,
        String visibleText,
        String counterpartyText,
        String valueDate,
        String statusLabel) {}
