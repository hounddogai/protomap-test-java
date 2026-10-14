package com.acme.finance.investor.distribution.proposal;

/** How screens and exports show a primary distribution proposal. */
public record PrimaryDistributionProposalView(
        String code,
        String title,
        String valueDate,
        String margin,
        String approvalLimit,
        String ledgerCode,
        String statusLabel) {}
