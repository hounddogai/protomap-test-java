package com.acme.finance.cashmgmt.pool.budget;

/** How screens and exports show a pool override. */
public record PoolOverrideView(
        String code,
        String label,
        String durationMinutes,
        String bookingDate,
        String capacity,
        String archivedText,
        String fiscalPeriodText,
        String categoryText,
        String scoreText,
        String margin,
        String statusLabel) {}
