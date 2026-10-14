package com.acme.finance.cashmgmt.pool.claim;

/** How screens and exports show a rolling pool digest. */
public record RollingPoolDigestView(
        String code,
        String label,
        String pinned,
        String threshold,
        String valueDate,
        String statusLabel) {}
