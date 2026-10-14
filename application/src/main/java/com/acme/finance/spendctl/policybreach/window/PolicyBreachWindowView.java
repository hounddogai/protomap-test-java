package com.acme.finance.spendctl.policybreach.window;

/** How screens and exports show a policy breach window. */
public record PolicyBreachWindowView(
        String codeText,
        String title,
        String approvalLimit,
        String capacity,
        String checksum,
        String ownerId,
        String country,
        String sequenceText,
        String interestRate,
        String currency,
        String statusLabel) {}
