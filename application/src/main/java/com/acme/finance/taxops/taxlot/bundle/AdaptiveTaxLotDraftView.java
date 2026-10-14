package com.acme.finance.taxops.taxlot.bundle;

/** How screens and exports show a adaptive tax lot draft. */
public record AdaptiveTaxLotDraftView(
        String codeText,
        String title,
        String threshold,
        String notesText,
        String margin,
        String windowDays,
        String timezoneText,
        String regionText,
        String statusLabel) {}
