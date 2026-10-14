package com.acme.finance.credit.creditline.budget;

/** How screens and exports show a primary credit line window. */
public record PrimaryCreditLineWindowView(
        String codeText,
        String nameText,
        String checksum,
        String expiresAt,
        String interestRate,
        String statusLabel) {}
