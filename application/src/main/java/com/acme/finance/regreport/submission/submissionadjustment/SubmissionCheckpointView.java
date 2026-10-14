package com.acme.finance.regreport.submission.submissionadjustment;

/** How screens and exports show a submission checkpoint. */
public record SubmissionCheckpointView(
        String code,
        String title,
        String contactEmail,
        String approvalLimit,
        String ledgerCode,
        String quantityText,
        String description,
        String budgetText,
        String region,
        String pinned,
        String statusLabel) {}
