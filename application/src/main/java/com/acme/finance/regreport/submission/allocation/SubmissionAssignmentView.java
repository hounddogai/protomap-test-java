package com.acme.finance.regreport.submission.allocation;

/** How screens and exports show a submission assignment. */
public record SubmissionAssignmentView(
        String code,
        String name,
        String archived,
        String durationMinutes,
        String visibleText,
        String maximum,
        String statusLabel) {}
