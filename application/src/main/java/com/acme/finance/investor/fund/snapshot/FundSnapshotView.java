package com.acme.finance.investor.fund.snapshot;

/** How screens and exports show a fund snapshot. */
public record FundSnapshotView(
        String code,
        String label,
        String approvalLimit,
        String updatedAt,
        String quantityText,
        String sequenceText,
        String statusLabel) {}
