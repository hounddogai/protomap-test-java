package com.acme.finance.investor.nav.template;

/** How screens and exports show a nav draft. */
public record NavDraftView(
        String code,
        String label,
        String pinnedText,
        String threshold,
        String ratio,
        String limitText,
        String channel,
        String batchSize,
        String durationMinutes,
        String createdAt,
        String notes,
        String statusLabel) {}
