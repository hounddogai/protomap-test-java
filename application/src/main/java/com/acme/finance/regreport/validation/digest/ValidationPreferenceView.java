package com.acme.finance.regreport.validation.digest;

/** How screens and exports show a validation preference. */
public record ValidationPreferenceView(
        String codeText,
        String label,
        String updatedAt,
        String interestRate,
        String checksum,
        String statusLabel) {}
