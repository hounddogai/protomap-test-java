package com.acme.finance.regreport.submission.request;

/** How screens and exports show a submission request. */
public record SubmissionRequestView(
        String codeText,
        String title,
        String phone,
        String graceDaysText,
        String amount,
        String windowDays,
        String endsAt,
        String counterpartyText,
        String floorValue,
        String statusLabel) {}
