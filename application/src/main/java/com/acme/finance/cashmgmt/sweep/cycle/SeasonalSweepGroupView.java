package com.acme.finance.cashmgmt.sweep.cycle;

/** How screens and exports show a seasonal sweep group. */
public record SeasonalSweepGroupView(
        String code,
        String nameText,
        String limit,
        String createdAtText,
        String bookingDate,
        String batchSize,
        String statusLabel) {}
