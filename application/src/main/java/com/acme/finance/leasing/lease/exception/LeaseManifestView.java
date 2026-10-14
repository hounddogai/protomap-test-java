package com.acme.finance.leasing.lease.exception;

/** How screens and exports show a lease manifest. */
public record LeaseManifestView(
        String code,
        String nameText,
        String weight,
        String archived,
        String discountText,
        String summary,
        String batchSize,
        String reviewer,
        String statusLabel) {}
