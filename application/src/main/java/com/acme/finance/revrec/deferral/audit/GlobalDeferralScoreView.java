package com.acme.finance.revrec.deferral.audit;

/** How screens and exports show a global deferral score. */
public record GlobalDeferralScoreView(
        String code,
        String label,
        String durationMinutesText,
        String channelText,
        String batchSize,
        String scoreText,
        String floorValue,
        String statusLabel) {}
