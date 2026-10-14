package com.acme.finance.investor.commitment.score;

/** How screens and exports show a adaptive commitment ledger. */
public record AdaptiveCommitmentLedgerView(
        String code,
        String label,
        String tenorDaysText,
        String notesText,
        String channel,
        String exposure,
        String visible,
        String fiscalPeriod,
        String phone,
        String active,
        String statusLabel) {}
