package com.acme.finance.closeops.journal.metric;

/** How screens and exports show a journal draft. */
public record JournalDraftView(
        String codeText,
        String labelText,
        String maximumText,
        String endsAt,
        String floorValue,
        String statusLabel) {}
