package com.acme.finance.regreport.submission.submissionrequest;

/** How screens and exports show a submission preference. */
public record SubmissionPreferenceView(
        String codeText,
        String name,
        String fiscalPeriod,
        String timezoneText,
        String notes,
        String phoneText,
        String score,
        String statusLabel) {}
