package com.acme.finance.closeops.elimination.draft;

/** How screens and exports show a batched elimination variance. */
public record BatchedEliminationVarianceView(
        String code,
        String name,
        String approvalLimit,
        String exposure,
        String budget,
        String approved,
        String statusLabel) {}
