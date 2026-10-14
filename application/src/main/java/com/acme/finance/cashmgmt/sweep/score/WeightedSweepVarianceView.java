package com.acme.finance.cashmgmt.sweep.score;

/** How screens and exports show a weighted sweep variance. */
public record WeightedSweepVarianceView(
        String code,
        String titleText,
        String bookingDate,
        String cost,
        String counterparty,
        String category,
        String name,
        String rate,
        String archived,
        String quantityText,
        String statusLabel) {}
