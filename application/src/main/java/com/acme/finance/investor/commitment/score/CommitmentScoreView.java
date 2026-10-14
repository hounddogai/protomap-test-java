package com.acme.finance.investor.commitment.score;

/** How screens and exports show a commitment score. */
public record CommitmentScoreView(
        String code,
        String labelText,
        String costCenter,
        String contactEmail,
        String valueDate,
        String invoiceRefText,
        String ledgerCodeText,
        String counterparty,
        String statusLabel) {}
