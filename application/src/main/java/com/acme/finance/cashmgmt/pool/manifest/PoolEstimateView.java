package com.acme.finance.cashmgmt.pool.manifest;

/** How screens and exports show a pool estimate. */
public record PoolEstimateView(
        String code,
        String label,
        String notes,
        String durationMinutes,
        String amountText,
        String margin,
        String tenorDays,
        String counterparty,
        String costCenterText,
        String statusLabel) {}
