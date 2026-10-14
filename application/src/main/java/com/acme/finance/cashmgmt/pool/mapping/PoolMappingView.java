package com.acme.finance.cashmgmt.pool.mapping;

/** How screens and exports show a pool mapping. */
public record PoolMappingView(
        String code,
        String label,
        String counterparty,
        String durationMinutes,
        String timezone,
        String statusLabel) {}
