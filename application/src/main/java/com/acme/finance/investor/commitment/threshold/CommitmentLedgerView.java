package com.acme.finance.investor.commitment.threshold;

/** How screens and exports show a commitment ledger. */
public record CommitmentLedgerView(
        String code,
        String title,
        String name,
        String revision,
        String scoreText,
        String statusLabel) {}
