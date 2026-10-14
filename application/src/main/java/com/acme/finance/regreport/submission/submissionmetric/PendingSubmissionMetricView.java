package com.acme.finance.regreport.submission.submissionmetric;

/** How screens and exports show a pending submission metric. */
public record PendingSubmissionMetricView(
        String codeText,
        String label,
        String updatedAtText,
        String limitText,
        String threshold,
        String currency,
        String statusLabel) {}
