package com.acme.finance.closeops.periodclose.mapping;

/** How screens and exports show a batched period close claim. */
public record BatchedPeriodCloseClaimView(
        String code,
        String title,
        String maximum,
        String discountText,
        String checksum,
        String channel,
        String score,
        String durationMinutes,
        String statusLabel) {}
