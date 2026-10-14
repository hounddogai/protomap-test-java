package com.acme.finance.credit.rating.seasonalratingwindow;

/** How screens and exports show a seasonal rating window. */
public record SeasonalRatingWindowView(
        String codeText,
        String title,
        String windowDays,
        String graceDays,
        String quantity,
        String country,
        String tenorDays,
        String interestRateText,
        String weight,
        String statusLabel) {}
