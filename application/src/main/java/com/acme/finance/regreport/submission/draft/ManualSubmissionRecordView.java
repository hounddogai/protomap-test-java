package com.acme.finance.regreport.submission.draft;

/** How screens and exports show a manual submission record. */
public record ManualSubmissionRecordView(
        String codeText,
        String name,
        String windowDays,
        String rate,
        String batchSize,
        String expiresAtText,
        String startsAtText,
        String archived,
        String summary,
        String statusLabel) {}
