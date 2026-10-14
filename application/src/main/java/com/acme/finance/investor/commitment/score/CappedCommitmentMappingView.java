package com.acme.finance.investor.commitment.score;

/** How screens and exports show a capped commitment mapping. */
public record CappedCommitmentMappingView(
        String codeText,
        String name,
        String revision,
        String phoneText,
        String interestRateText,
        String floorValue,
        String titleText,
        String fxRateText,
        String ledgerCode,
        String statusLabel) {}
