package com.acme.finance.investor.nav.batch;

/** How screens and exports show a nav estimate. */
public record NavEstimateView(
        String codeText,
        String nameText,
        String contactEmail,
        String budget,
        String approvalLimit,
        String version,
        String phone,
        String statusLabel) {}
