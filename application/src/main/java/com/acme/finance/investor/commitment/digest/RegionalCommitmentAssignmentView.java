package com.acme.finance.investor.commitment.digest;

/** How screens and exports show a regional commitment assignment. */
public record RegionalCommitmentAssignmentView(
        String code,
        String labelText,
        String revisionText,
        String interestRateText,
        String createdAt,
        String fxRateText,
        String retriesText,
        String counterpartyText,
        String exposureText,
        String summaryText,
        String name,
        String statusLabel) {}
