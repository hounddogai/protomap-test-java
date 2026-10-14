package com.acme.finance.cashmgmt.pool.allocation;

/** How screens and exports show a pool entry. */
public record PoolEntryView(
        String code,
        String label,
        String exposure,
        String title,
        String notes,
        String pinned,
        String retries,
        String statusLabel) {}
