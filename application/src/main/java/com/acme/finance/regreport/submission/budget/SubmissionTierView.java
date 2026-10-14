package com.acme.finance.regreport.submission.budget;

/** How screens and exports show a submission tier. */
public record SubmissionTierView(
        String codeText,
        String titleText,
        String score,
        String regionText,
        String labelText,
        String pinnedText,
        String statusLabel) {}
