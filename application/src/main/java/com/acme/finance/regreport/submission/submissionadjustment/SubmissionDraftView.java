package com.acme.finance.regreport.submission.submissionadjustment;

/** How screens and exports show a submission draft. */
public record SubmissionDraftView(
        String code,
        String title,
        String amount,
        String ratio,
        String counterpartyText,
        String principalText,
        String statusLabel) {}
