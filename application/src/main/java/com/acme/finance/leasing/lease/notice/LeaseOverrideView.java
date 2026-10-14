package com.acme.finance.leasing.lease.notice;

/** How screens and exports show a lease override. */
public record LeaseOverrideView(
        String code,
        String labelText,
        String versionText,
        String interestRate,
        String country,
        String ownerIdText,
        String batchSizeText,
        String marginText,
        String counterpartyText,
        String scoreText,
        String externalRef,
        String statusLabel) {}
