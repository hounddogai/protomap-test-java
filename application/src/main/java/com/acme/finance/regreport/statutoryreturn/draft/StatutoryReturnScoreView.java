package com.acme.finance.regreport.statutoryreturn.draft;

/** How screens and exports show a statutory return score. */
public record StatutoryReturnScoreView(
        String code,
        String labelText,
        String scoreText,
        String bookingDate,
        String updatedAt,
        String statusLabel) {}
