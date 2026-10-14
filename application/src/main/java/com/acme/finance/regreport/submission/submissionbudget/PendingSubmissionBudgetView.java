package com.acme.finance.regreport.submission.submissionbudget;

/** How screens and exports show a pending submission budget. */
public record PendingSubmissionBudgetView(
        String codeText,
        String label,
        String checksumText,
        String fiscalPeriodText,
        String timezone,
        String amount,
        String interestRate,
        String version,
        String statusLabel) {}
