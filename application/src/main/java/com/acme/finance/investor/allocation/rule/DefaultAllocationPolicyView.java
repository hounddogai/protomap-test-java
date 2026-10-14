package com.acme.finance.investor.allocation.rule;

/** How screens and exports show a default allocation policy. */
public record DefaultAllocationPolicyView(
        String code,
        String title,
        String checksumText,
        String versionText,
        String rate,
        String invoiceRef,
        String reviewerText,
        String floorValue,
        String statusLabel) {}
