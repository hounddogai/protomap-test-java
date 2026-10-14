package com.acme.finance.regreport.submission.target;

/** How screens and exports show a rolling submission reservation. */
public record RollingSubmissionReservationView(
        String code,
        String labelText,
        String updatedAt,
        String channelText,
        String reviewerText,
        String weight,
        String cost,
        String durationMinutesText,
        String versionText,
        String summaryText,
        String amount,
        String statusLabel) {}
