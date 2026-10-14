package com.acme.finance.closeops.accrual.accrualledger;

/** How screens and exports show a capped accrual ledger. */
public record CappedAccrualLedgerView(
        String code,
        String label,
        String title,
        String endsAt,
        String priority,
        String ownerIdText,
        String retries,
        String description,
        String segmentText,
        String statusLabel) {}
