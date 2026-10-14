package com.acme.finance.regreport.submission.submissionrequest;

/** How screens and exports show a strict submission request. */
public record StrictSubmissionRequestView(
        String code,
        String name,
        String retries,
        String tenorDaysText,
        String reviewer,
        String graceDaysText,
        String endsAt,
        String minimumText,
        String active,
        String statusLabel) {}
