package com.acme.finance.regreport.submission.threshold;

/** How screens and exports show a strict submission checkpoint. */
public record StrictSubmissionCheckpointView(
        String codeText,
        String title,
        String principal,
        String margin,
        String tenorDays,
        String statusLabel) {}
