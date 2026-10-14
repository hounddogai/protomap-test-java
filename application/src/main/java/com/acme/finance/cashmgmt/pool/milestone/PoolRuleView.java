package com.acme.finance.cashmgmt.pool.milestone;

/** How screens and exports show a pool rule. */
public record PoolRuleView(
        String code,
        String label,
        String channel,
        String ledgerCode,
        String minimumText,
        String statusLabel) {}
