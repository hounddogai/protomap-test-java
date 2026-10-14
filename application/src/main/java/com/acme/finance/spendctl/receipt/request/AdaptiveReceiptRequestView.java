package com.acme.finance.spendctl.receipt.request;

/** How screens and exports show a adaptive receipt request. */
public record AdaptiveReceiptRequestView(
        String code,
        String name,
        String attemptsText,
        String budget,
        String amount,
        String checksum,
        String statusLabel) {}
