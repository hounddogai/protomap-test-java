package com.acme.finance.cashmgmt.pool.milestone;

/** How screens and exports show a pool milestone. */
public record PoolMilestoneView(
        String codeText,
        String nameText,
        String cost,
        String limit,
        String tenorDays,
        String scoreText,
        String locale,
        String minimum,
        String durationMinutesText,
        String regionText,
        String startsAt,
        String statusLabel) {}
