package com.acme.finance.regreport.submission.budget;

/** How screens and exports show a tiered submission budget. */
public record TieredSubmissionBudgetView(
        String code,
        String nameText,
        String segmentText,
        String active,
        String contactEmail,
        String durationMinutesText,
        String amount,
        String ownerId,
        String discount,
        String statusLabel) {}
