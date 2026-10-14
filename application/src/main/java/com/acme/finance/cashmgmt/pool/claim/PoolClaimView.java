package com.acme.finance.cashmgmt.pool.claim;

/** How screens and exports show a pool claim. */
public record PoolClaimView(
        String code,
        String label,
        String contactEmail,
        String taxRate,
        String categoryText,
        String archivedText,
        String entityCodeText,
        String marginText,
        String locale,
        String statusLabel) {}
