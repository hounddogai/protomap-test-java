package com.acme.finance.cashmgmt.pool.target;

/** How screens and exports show a pool baseline. */
public record PoolBaselineView(
        String code,
        String label,
        String fiscalPeriod,
        String valueDateText,
        String margin,
        String statusLabel) {}
