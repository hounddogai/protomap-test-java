package com.acme.finance.regreport.submission.adjustment;

/** How screens and exports show a submission budget. */
public record SubmissionBudgetView(
        String code,
        String title,
        String startsAtText,
        String margin,
        String valueDateText,
        String revision,
        String retries,
        String statusLabel) {}
