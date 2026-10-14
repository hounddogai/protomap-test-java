package com.acme.finance.investor.commitment.recorditem;

/** How screens and exports show a manual commitment record. */
public record ManualCommitmentRecordView(
        String code,
        String labelText,
        String locale,
        String category,
        String margin,
        String costText,
        String statusLabel) {}
