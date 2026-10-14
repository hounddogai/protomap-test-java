package com.acme.finance.investor.commitment.snapshot;

/** How screens and exports show a global commitment snapshot. */
public record GlobalCommitmentSnapshotView(
        String code,
        String labelText,
        String bookingDate,
        String glAccountText,
        String maximum,
        String statusLabel) {}
