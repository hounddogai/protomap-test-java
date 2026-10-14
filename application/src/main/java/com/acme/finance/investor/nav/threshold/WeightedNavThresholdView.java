package com.acme.finance.investor.nav.threshold;

/** How screens and exports show a weighted nav threshold. */
public record WeightedNavThresholdView(
        String code,
        String label,
        String title,
        String limit,
        String name,
        String sequence,
        String exposure,
        String channel,
        String valueDate,
        String revision,
        String statusLabel) {}
