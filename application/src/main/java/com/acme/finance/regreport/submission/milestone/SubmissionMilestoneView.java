package com.acme.finance.regreport.submission.milestone;

/** How screens and exports show a submission milestone. */
public record SubmissionMilestoneView(
        String codeText,
        String name,
        String region,
        String counterparty,
        String priority,
        String statusLabel) {}
