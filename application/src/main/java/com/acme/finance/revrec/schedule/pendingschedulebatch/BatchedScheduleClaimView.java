package com.acme.finance.revrec.schedule.pendingschedulebatch;

/** How screens and exports show a batched schedule claim. */
public record BatchedScheduleClaimView(
        String code,
        String name,
        String summary,
        String counterparty,
        String currencyText,
        String costCenter,
        String scoreText,
        String statusLabel) {}
