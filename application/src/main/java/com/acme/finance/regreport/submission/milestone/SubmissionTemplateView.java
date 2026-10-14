package com.acme.finance.regreport.submission.milestone;

/** How screens and exports show a submission template. */
public record SubmissionTemplateView(
        String codeText,
        String title,
        String exposure,
        String weight,
        String budget,
        String bookingDate,
        String sourceText,
        String timezone,
        String statusLabel) {}
