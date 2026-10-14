package com.acme.finance.investor.commitment.cycle;

/** How screens and exports show a lenient commitment cycle. */
public record LenientCommitmentCycleView(
        String codeText,
        String titleText,
        String segmentText,
        String visibleText,
        String currency,
        String reviewer,
        String fxRate,
        String regionText,
        String ownerId,
        String counterparty,
        String statusLabel) {}
