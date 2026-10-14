package com.acme.finance.investor.commitment.target;

/** How screens and exports show a commitment target. */
public record CommitmentTargetView(
        String code,
        String titleText,
        String margin,
        String ledgerCodeText,
        String floorValue,
        String summaryText,
        String checksum,
        String rate,
        String bookingDate,
        String statusLabel) {}
