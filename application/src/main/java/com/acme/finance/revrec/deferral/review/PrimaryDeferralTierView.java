package com.acme.finance.revrec.deferral.review;

/** How screens and exports show a primary deferral tier. */
public record PrimaryDeferralTierView(
        String code,
        String label,
        String createdAt,
        String visible,
        String batchSize,
        String ratio,
        String margin,
        String statusLabel) {}
