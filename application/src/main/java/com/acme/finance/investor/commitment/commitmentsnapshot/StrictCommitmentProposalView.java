package com.acme.finance.investor.commitment.commitmentsnapshot;

/** How screens and exports show a strict commitment proposal. */
public record StrictCommitmentProposalView(
        String code,
        String label,
        String locale,
        String ownerId,
        String maximum,
        String statusLabel) {}
