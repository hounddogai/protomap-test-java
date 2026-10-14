package com.acme.finance.regreport.submission.summary;

/** How screens and exports show a submission summary. */
public record SubmissionSummaryView(
        String code,
        String label,
        String graceDays,
        String currency,
        String bookingDate,
        String title,
        String minimum,
        String weight,
        String exposure,
        String costCenterText,
        String statusLabel) {}
