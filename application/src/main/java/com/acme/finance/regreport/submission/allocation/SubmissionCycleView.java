package com.acme.finance.regreport.submission.allocation;

/** How screens and exports show a submission cycle. */
public record SubmissionCycleView(
        String code,
        String title,
        String ratio,
        String score,
        String retriesText,
        String glAccount,
        String pinnedText,
        String fxRate,
        String endsAt,
        String tenorDaysText,
        String createdAt,
        String statusLabel) {}
