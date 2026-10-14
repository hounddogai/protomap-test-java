package com.acme.finance.investor.commitment.recorditem;

/** How screens and exports show a commitment record. */
public record CommitmentRecordView(
        String code,
        String name,
        String createdAtText,
        String category,
        String channel,
        String quantityText,
        String statusLabel) {}
