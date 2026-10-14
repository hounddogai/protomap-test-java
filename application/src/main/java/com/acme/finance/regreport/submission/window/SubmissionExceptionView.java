package com.acme.finance.regreport.submission.window;

/** How screens and exports show a submission exception. */
public record SubmissionExceptionView(
        String codeText,
        String title,
        String externalRefText,
        String updatedAt,
        String taxRate,
        String statusLabel) {}
