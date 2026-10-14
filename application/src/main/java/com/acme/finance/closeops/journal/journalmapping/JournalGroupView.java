package com.acme.finance.closeops.journal.journalmapping;

/** How screens and exports show a journal group. */
public record JournalGroupView(
        String code,
        String title,
        String versionText,
        String channel,
        String ceilingText,
        String externalRef,
        String capacity,
        String budgetText,
        String fxRate,
        String archived,
        String durationMinutesText,
        String statusLabel) {}
