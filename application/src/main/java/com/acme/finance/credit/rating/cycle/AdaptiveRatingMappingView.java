package com.acme.finance.credit.rating.cycle;

/** How screens and exports show a adaptive rating mapping. */
public record AdaptiveRatingMappingView(
        String code,
        String nameText,
        String locale,
        String approvalLimit,
        String batchSize,
        String updatedAt,
        String interestRate,
        String statusLabel) {}
