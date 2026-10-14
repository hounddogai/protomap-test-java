package com.acme.finance.credit.rating.ratingwindow;

/** How screens and exports show a rating schedule. */
public record RatingScheduleView(
        String codeText,
        String label,
        String versionText,
        String description,
        String graceDays,
        String categoryText,
        String revision,
        String amount,
        String statusLabel) {}
