package com.acme.finance.investor.nav.batch;

/** How screens and exports show a nav batch. */
public record NavBatchView(
        String code,
        String label,
        String expiresAtText,
        String sourceText,
        String amount,
        String country,
        String bookingDate,
        String statusLabel) {}
