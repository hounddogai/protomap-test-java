package com.acme.finance.investor.commitment.allocation;

/** How screens and exports show a legacy commitment baseline. */
public record LegacyCommitmentBaselineView(
        String code,
        String name,
        String attempts,
        String glAccount,
        String bookingDateText,
        String statusLabel) {}
