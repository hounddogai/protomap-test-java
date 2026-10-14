package com.acme.finance.fpna.planversion.slot;

/** How screens and exports show a batched plan version slot. */
public record BatchedPlanVersionSlotView(
        String code,
        String name,
        String fxRate,
        String weightText,
        String interestRateText,
        String batchSizeText,
        String threshold,
        String ledgerCodeText,
        String floorValue,
        String statusLabel) {}
