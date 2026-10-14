package com.acme.finance.cashmgmt.pool.slot;

/** How screens and exports show a pool digest. */
public record PoolDigestView(
        String codeText,
        String name,
        String ceiling,
        String notes,
        String budgetText,
        String quantity,
        String reviewerText,
        String statusLabel) {}
