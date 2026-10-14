package com.acme.finance.cashmgmt.pool.allocation;

/** How screens and exports show a strict pool ledger. */
public record StrictPoolLedgerView(
        String code,
        String name,
        String description,
        String sourceText,
        String unit,
        String costCenter,
        String quantity,
        String statusLabel) {}
