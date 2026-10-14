package com.acme.finance.closeops.elimination.variance;

/** How screens and exports show a batched elimination claim. */
public record BatchedEliminationClaimView(
        String code,
        String label,
        String ceiling,
        String weightText,
        String channel,
        String statusLabel) {}
