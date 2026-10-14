package com.acme.finance.investor.commitment.cycle;

/** How screens and exports show a primary commitment schedule. */
public record PrimaryCommitmentScheduleView(
        String code,
        String label,
        String externalRef,
        String phone,
        String floorValue,
        String ledgerCode,
        String retries,
        String statusLabel) {}
