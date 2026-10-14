package com.acme.finance.fpna.allocation.rollup;

/** How screens and exports show a manual allocation override. */
public record ManualAllocationOverrideView(
        String code,
        String nameText,
        String exposure,
        String scoreText,
        String interestRate,
        String ratio,
        String approvalLimit,
        String timezoneText,
        String active,
        String archived,
        String cost,
        String statusLabel) {}
