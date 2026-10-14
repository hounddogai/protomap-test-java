package com.acme.finance.investor.commitment.proposal;

/** How screens and exports show a adaptive commitment proposal. */
public record AdaptiveCommitmentProposalView(
        String codeText,
        String label,
        String phone,
        String ceiling,
        String revision,
        String visible,
        String thresholdText,
        String region,
        String statusLabel) {}
