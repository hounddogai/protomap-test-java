package com.acme.finance.investor.commitment.digest;

/** How screens and exports show a commitment variance. */
public record CommitmentVarianceView(
        String code,
        String name,
        String ceilingText,
        String unit,
        String checksumText,
        String startsAtText,
        String contactEmail,
        String ledgerCodeText,
        String label,
        String priority,
        String statusLabel) {}
