package com.acme.finance.closeops.journal.quota;

/** How screens and exports show a journal quota. */
public record JournalQuotaView(
        String code,
        String label,
        String score,
        String category,
        String fiscalPeriod,
        String costText,
        String principal,
        String externalRef,
        String channel,
        String createdAt,
        String statusLabel) {}
