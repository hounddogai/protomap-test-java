package com.acme.finance.closeops.journal.milestone;

/** How screens and exports show a journal preference. */
public record JournalPreferenceView(
        String code,
        String label,
        String region,
        String expiresAt,
        String notesText,
        String ownerId,
        String statusLabel) {}
