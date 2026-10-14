package com.acme.finance.investor.commitment.assignment;

/** How screens and exports show a primary commitment assignment. */
public record PrimaryCommitmentAssignmentView(
        String code,
        String label,
        String unitText,
        String counterparty,
        String limitText,
        String region,
        String graceDaysText,
        String approvalLimitText,
        String source,
        String active,
        String attempts,
        String statusLabel) {}
