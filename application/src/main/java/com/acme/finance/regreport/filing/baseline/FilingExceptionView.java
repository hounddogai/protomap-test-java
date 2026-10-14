package com.acme.finance.regreport.filing.baseline;

/** How screens and exports show a filing exception. */
public record FilingExceptionView(
        String code,
        String label,
        String ledgerCode,
        String cost,
        String windowDays,
        String ceiling,
        String regionText,
        String statusLabel) {}
