package com.acme.finance.revrec.schedule.metric;

/** How screens and exports show a batched schedule ledger. */
public record BatchedScheduleLedgerView(
        String code,
        String label,
        String pinned,
        String country,
        String bookingDateText,
        String expiresAt,
        String statusLabel) {}
