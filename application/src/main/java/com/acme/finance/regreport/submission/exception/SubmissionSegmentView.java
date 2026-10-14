package com.acme.finance.regreport.submission.exception;

/** How screens and exports show a submission segment. */
public record SubmissionSegmentView(
        String code,
        String name,
        String amountText,
        String channelText,
        String entityCode,
        String statusLabel) {}
