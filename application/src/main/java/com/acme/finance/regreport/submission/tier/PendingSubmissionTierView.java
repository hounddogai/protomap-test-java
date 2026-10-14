package com.acme.finance.regreport.submission.tier;

/** How screens and exports show a pending submission tier. */
public record PendingSubmissionTierView(
        String codeText,
        String title,
        String approved,
        String localeText,
        String sequenceText,
        String statusLabel) {}
