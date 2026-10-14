package com.acme.finance.investor.commitment.score;

/** How screens and exports show a commitment schedule. */
public record CommitmentScheduleView(
        String code,
        String label,
        String endsAt,
        String scoreText,
        String name,
        String costText,
        String rateText,
        String statusLabel) {}
