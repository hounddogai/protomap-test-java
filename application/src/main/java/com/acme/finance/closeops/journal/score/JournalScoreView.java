package com.acme.finance.closeops.journal.score;

/** How screens and exports show a journal score. */
public record JournalScoreView(
        String code,
        String title,
        String floorValue,
        String valueDate,
        String invoiceRefText,
        String bookingDate,
        String endsAtText,
        String durationMinutes,
        String principal,
        String reviewer,
        String revisionText,
        String statusLabel) {}
