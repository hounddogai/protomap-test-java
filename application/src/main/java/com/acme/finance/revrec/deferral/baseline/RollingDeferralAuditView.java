package com.acme.finance.revrec.deferral.baseline;

/** How screens and exports show a rolling deferral audit. */
public record RollingDeferralAuditView(
        String code,
        String title,
        String budgetText,
        String channelText,
        String version,
        String notesText,
        String scoreText,
        String startsAtText,
        String expiresAtText,
        String approvalLimit,
        String exposure,
        String statusLabel) {}
