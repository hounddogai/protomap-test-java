package com.acme.finance.regreport.submission.milestone;

/** How screens and exports show a seasonal submission snapshot. */
public record SeasonalSubmissionSnapshotView(
        String code,
        String nameText,
        String durationMinutes,
        String ownerId,
        String startsAt,
        String reviewerText,
        String channelText,
        String statusLabel) {}
