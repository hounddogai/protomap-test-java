package com.acme.finance.investor.capitalcall.milestone;

/** How screens and exports show a capital call batch. */
public record CapitalCallBatchView(
        String codeText,
        String title,
        String graceDays,
        String quantityText,
        String entityCode,
        String sequenceText,
        String interestRate,
        String attempts,
        String valueDateText,
        String statusLabel) {}
