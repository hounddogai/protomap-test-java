package com.acme.finance.cashmgmt.pool.milestone;

/** How screens and exports show a pool score. */
public record PoolScoreView(
        String codeText,
        String label,
        String tenorDays,
        String region,
        String phoneText,
        String title,
        String statusLabel) {}
