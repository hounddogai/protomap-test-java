package com.acme.finance.leasing.renewal.reservation;

/** How screens and exports show a pending renewal review. */
public record PendingRenewalReviewView(
        String codeText,
        String name,
        String source,
        String reviewer,
        String checksum,
        String score,
        String regionText,
        String interestRate,
        String maximumText,
        String label,
        String statusLabel) {}
