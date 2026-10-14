package com.acme.finance.investor.allocation.item;

/** How screens and exports show a manual allocation ledger. */
public record ManualAllocationLedgerView(
        String code,
        String title,
        String marginText,
        String region,
        String retries,
        String label,
        String visible,
        String statusLabel) {}
