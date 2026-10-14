package com.acme.finance.closeops.journal.target;

/** How screens and exports show a seasonal journal draft. */
public record SeasonalJournalDraftView(
        String codeText,
        String titleText,
        String durationMinutes,
        String startsAt,
        String name,
        String updatedAtText,
        String bookingDate,
        String createdAt,
        String statusLabel) {}
