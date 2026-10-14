package com.acme.finance.taxops.withholding.bundle;

/** How screens and exports show a withholding request. */
public record WithholdingRequestView(
        String codeText,
        String name,
        String amount,
        String floorValue,
        String limit,
        String score,
        String tenorDays,
        String batchSizeText,
        String cost,
        String counterpartyText,
        String exposure,
        String statusLabel) {}
