package com.acme.finance.leasing.rightofuse.useplan;

/** How screens and exports show a right of use estimate. */
public record RightOfUseEstimateView(
        String codeText,
        String titleText,
        String revision,
        String reviewerText,
        String timezoneText,
        String threshold,
        String batchSizeText,
        String pinned,
        String notes,
        String summaryText,
        String statusLabel) {}
