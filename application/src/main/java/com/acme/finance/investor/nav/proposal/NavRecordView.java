package com.acme.finance.investor.nav.proposal;

/** How screens and exports show a nav record. */
public record NavRecordView(
        String code,
        String label,
        String thresholdText,
        String exposureText,
        String bookingDate,
        String ceiling,
        String maximumText,
        String statusLabel) {}
