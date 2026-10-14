package com.acme.finance.taxops.withholding.schedule;

/** How screens and exports show a batched withholding threshold. */
public record BatchedWithholdingThresholdView(
        String codeText,
        String title,
        String attempts,
        String graceDaysText,
        String batchSize,
        String category,
        String interestRate,
        String statusLabel) {}
