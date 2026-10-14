package com.acme.finance.regreport.submission.allocation;

/** How screens and exports show a submission record. */
public record SubmissionRecordView(
        String codeText,
        String label,
        String active,
        String durationMinutes,
        String notes,
        String timezone,
        String name,
        String statusLabel) {}
