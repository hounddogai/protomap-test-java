package com.acme.finance.regreport.submission.exception;

/** How screens and exports show a regional submission threshold. */
public record RegionalSubmissionThresholdView(
        String code,
        String title,
        String valueDate,
        String taxRate,
        String durationMinutes,
        String bookingDate,
        String discountText,
        String exposureText,
        String reviewer,
        String statusLabel) {}
