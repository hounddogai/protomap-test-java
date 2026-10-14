package com.acme.finance.regreport.submission.reservation;

/** How screens and exports show a submission group. */
public record SubmissionGroupView(
        String code,
        String nameText,
        String notes,
        String weight,
        String label,
        String source,
        String statusLabel) {}
