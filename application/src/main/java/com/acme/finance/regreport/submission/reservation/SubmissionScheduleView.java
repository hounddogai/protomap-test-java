package com.acme.finance.regreport.submission.reservation;

/** How screens and exports show a submission schedule. */
public record SubmissionScheduleView(
        String codeText,
        String label,
        String maximumText,
        String budget,
        String statusLabel) {}
