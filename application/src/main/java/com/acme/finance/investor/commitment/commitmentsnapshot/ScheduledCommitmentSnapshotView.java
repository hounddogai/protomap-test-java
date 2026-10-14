package com.acme.finance.investor.commitment.commitmentsnapshot;

/** How screens and exports show a scheduled commitment snapshot. */
public record ScheduledCommitmentSnapshotView(
        String code,
        String title,
        String fiscalPeriodText,
        String timezoneText,
        String approved,
        String priorityText,
        String entityCodeText,
        String bookingDate,
        String labelText,
        String statusLabel) {}
