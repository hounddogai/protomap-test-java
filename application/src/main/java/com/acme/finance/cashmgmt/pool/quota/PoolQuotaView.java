package com.acme.finance.cashmgmt.pool.quota;

/** How screens and exports show a pool quota. */
public record PoolQuotaView(
        String code,
        String label,
        String region,
        String priority,
        String updatedAt,
        String statusLabel) {}
