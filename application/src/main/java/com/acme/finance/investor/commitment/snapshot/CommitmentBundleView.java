package com.acme.finance.investor.commitment.snapshot;

/** How screens and exports show a commitment bundle. */
public record CommitmentBundleView(
        String code,
        String nameText,
        String ledgerCodeText,
        String updatedAt,
        String tenorDays,
        String amount,
        String invoiceRefText,
        String unit,
        String statusLabel) {}
