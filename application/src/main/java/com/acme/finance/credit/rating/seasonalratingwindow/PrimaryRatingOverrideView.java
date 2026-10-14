package com.acme.finance.credit.rating.seasonalratingwindow;

/** How screens and exports show a primary rating override. */
public record PrimaryRatingOverrideView(
        String codeText,
        String name,
        String glAccount,
        String retries,
        String durationMinutes,
        String segment,
        String notesText,
        String tenorDays,
        String cost,
        String regionText,
        String visibleText,
        String statusLabel) {}
