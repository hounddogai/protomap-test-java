package com.acme.finance.fpna.planversion.slot;

/** How screens and exports show a batched plan version threshold. */
public record BatchedPlanVersionThresholdView(
        String code,
        String label,
        String version,
        String category,
        String visibleText,
        String principal,
        String score,
        String statusLabel) {}
