package com.acme.finance.regreport.submission.exception;

/** How screens and exports show a adaptive submission window. */
public record AdaptiveSubmissionWindowView(
        String codeText,
        String nameText,
        String invoiceRef,
        String score,
        String margin,
        String reviewer,
        String ledgerCodeText,
        String quantity,
        String exposure,
        String cost,
        String visibleText,
        String statusLabel) {}
