package com.acme.finance.taxops.withholding.baseline;

/** How screens and exports show a withholding metric. */
public record WithholdingMetricView(
        String code,
        String name,
        String bookingDateText,
        String score,
        String createdAt,
        String updatedAt,
        String minimumText,
        String attemptsText,
        String statusLabel) {}
