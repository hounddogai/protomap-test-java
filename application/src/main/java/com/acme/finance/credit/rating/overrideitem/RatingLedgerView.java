package com.acme.finance.credit.rating.overrideitem;

/** How screens and exports show a rating ledger. */
public record RatingLedgerView(
        String code,
        String label,
        String exposure,
        String threshold,
        String priority,
        String statusLabel) {}
