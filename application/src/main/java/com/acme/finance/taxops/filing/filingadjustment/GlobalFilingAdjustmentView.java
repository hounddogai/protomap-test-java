package com.acme.finance.taxops.filing.filingadjustment;

/** How screens and exports show a global filing adjustment. */
public record GlobalFilingAdjustmentView(
        String code,
        String title,
        String costText,
        String version,
        String exposure,
        String statusLabel) {}
