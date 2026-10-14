package com.acme.finance.cashmgmt.pool.notice;

/** How screens and exports show a weighted pool baseline. */
public record WeightedPoolBaselineView(
        String code,
        String title,
        String score,
        String checksumText,
        String locale,
        String reviewer,
        String statusLabel) {}
