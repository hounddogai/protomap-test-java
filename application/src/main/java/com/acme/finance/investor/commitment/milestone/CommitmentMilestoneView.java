package com.acme.finance.investor.commitment.milestone;

/** How screens and exports show a commitment milestone. */
public record CommitmentMilestoneView(
        String code,
        String name,
        String category,
        String principal,
        String amountText,
        String unitText,
        String statusLabel) {}
