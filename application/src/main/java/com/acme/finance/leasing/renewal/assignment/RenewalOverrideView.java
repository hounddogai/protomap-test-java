package com.acme.finance.leasing.renewal.assignment;

/** How screens and exports show a renewal override. */
public record RenewalOverrideView(
        String codeText,
        String title,
        String endsAt,
        String graceDaysText,
        String budget,
        String bookingDate,
        String statusLabel) {}
