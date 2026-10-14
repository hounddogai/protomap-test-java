package com.acme.finance.investor.commitment.reservation;

/** How screens and exports show a global commitment proposal. */
public record GlobalCommitmentProposalView(
        String code,
        String title,
        String ledgerCodeText,
        String currency,
        String sequence,
        String ratio,
        String capacity,
        String score,
        String limit,
        String statusLabel) {}
