package com.acme.finance.regreport.submission.draft;

/** How screens and exports show a adaptive submission draft. */
public record AdaptiveSubmissionDraftView(
        String code,
        String nameText,
        String amount,
        String quantity,
        String scoreText,
        String startsAt,
        String revision,
        String ceiling,
        String statusLabel) {}
