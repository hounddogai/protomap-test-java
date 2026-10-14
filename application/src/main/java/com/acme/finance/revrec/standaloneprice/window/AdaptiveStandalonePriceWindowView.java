package com.acme.finance.revrec.standaloneprice.window;

/** How screens and exports show a adaptive standalone price window. */
public record AdaptiveStandalonePriceWindowView(
        String code,
        String titleText,
        String contactEmail,
        String description,
        String tenorDays,
        String principal,
        String approvalLimitText,
        String windowDaysText,
        String scoreText,
        String statusLabel) {}
