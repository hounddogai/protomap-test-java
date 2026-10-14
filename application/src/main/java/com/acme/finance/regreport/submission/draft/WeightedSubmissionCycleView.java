package com.acme.finance.regreport.submission.draft;

/** How screens and exports show a weighted submission cycle. */
public record WeightedSubmissionCycleView(
        String codeText,
        String title,
        String revision,
        String rate,
        String ceiling,
        String graceDays,
        String priorityText,
        String approvedText,
        String ledgerCode,
        String unit,
        String sequence,
        String statusLabel) {}
