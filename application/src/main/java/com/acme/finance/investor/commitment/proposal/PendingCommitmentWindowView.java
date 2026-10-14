package com.acme.finance.investor.commitment.proposal;

/** How screens and exports show a pending commitment window. */
public record PendingCommitmentWindowView(
        String codeText,
        String label,
        String principalText,
        String minimumText,
        String startsAt,
        String counterparty,
        String expiresAt,
        String active,
        String weight,
        String category,
        String statusLabel) {}
