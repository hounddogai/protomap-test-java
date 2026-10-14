package com.acme.finance.closeops.journal.schedule;

/** How screens and exports show a legacy journal draft. */
public record LegacyJournalDraftView(
        String code,
        String name,
        String label,
        String approvalLimit,
        String capacity,
        String statusLabel) {}
