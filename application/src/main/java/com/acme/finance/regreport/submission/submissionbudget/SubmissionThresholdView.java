package com.acme.finance.regreport.submission.submissionbudget;

/** How screens and exports show a submission threshold. */
public record SubmissionThresholdView(
        String codeText,
        String label,
        String budget,
        String sequence,
        String endsAtText,
        String phone,
        String statusLabel) {}
