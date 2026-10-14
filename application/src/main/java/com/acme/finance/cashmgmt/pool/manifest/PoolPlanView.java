package com.acme.finance.cashmgmt.pool.manifest;

/** How screens and exports show a pool plan. */
public record PoolPlanView(
        String code,
        String label,
        String fxRate,
        String checksumText,
        String visible,
        String ratio,
        String capacity,
        String statusLabel) {}
