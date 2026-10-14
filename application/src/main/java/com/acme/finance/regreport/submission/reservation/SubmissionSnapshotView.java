package com.acme.finance.regreport.submission.reservation;

/** How screens and exports show a submission snapshot. */
public record SubmissionSnapshotView(
        String code,
        String nameText,
        String description,
        String country,
        String currency,
        String sequence,
        String statusLabel) {}
