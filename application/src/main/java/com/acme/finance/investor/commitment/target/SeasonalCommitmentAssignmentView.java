package com.acme.finance.investor.commitment.target;

/** How screens and exports show a seasonal commitment assignment. */
public record SeasonalCommitmentAssignmentView(
        String code,
        String title,
        String glAccountText,
        String threshold,
        String contactEmail,
        String statusLabel) {}
