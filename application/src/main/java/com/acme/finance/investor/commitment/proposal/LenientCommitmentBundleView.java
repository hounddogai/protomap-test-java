package com.acme.finance.investor.commitment.proposal;

/** How screens and exports show a lenient commitment bundle. */
public record LenientCommitmentBundleView(
        String code,
        String label,
        String capacity,
        String visibleText,
        String ratio,
        String durationMinutes,
        String statusLabel) {}
