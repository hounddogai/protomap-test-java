package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** How screens and exports show a tiered sweep review. */
public record TieredSweepReviewView(
        String code,
        String name,
        String activeText,
        String currencyText,
        String cost,
        String channel,
        String principalText,
        String reviewer,
        String version,
        String interestRate,
        String quantity,
        String statusLabel) {}
