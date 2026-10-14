package com.acme.finance.regreport.submission.submissionmetric;

/** How screens and exports show a submission forecast. */
public record SubmissionForecastView(
        String code,
        String label,
        String sequence,
        String bookingDate,
        String timezoneText,
        String expiresAtText,
        String locale,
        String budget,
        String statusLabel) {}
