package com.acme.finance.cashmgmt.sweep.sweepcycle;

/** How screens and exports show a tiered sweep batch. */
public record TieredSweepBatchView(
        String code,
        String nameText,
        String segmentText,
        String reviewerText,
        String amountText,
        String categoryText,
        String statusLabel) {}
