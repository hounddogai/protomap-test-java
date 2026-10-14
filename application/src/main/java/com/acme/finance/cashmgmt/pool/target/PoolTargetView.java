package com.acme.finance.cashmgmt.pool.target;

/** How screens and exports show a pool target. */
public record PoolTargetView(
        String code,
        String label,
        String expiresAtText,
        String thresholdText,
        String archivedText,
        String batchSize,
        String ledgerCode,
        String glAccountText,
        String marginText,
        String statusLabel) {}
