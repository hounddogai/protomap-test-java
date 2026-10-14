package com.acme.finance.leasing.lease.slot;

/** How screens and exports show a lease tier. */
public record LeaseTierView(
        String code,
        String label,
        String expiresAt,
        String interestRate,
        String weight,
        String region,
        String createdAt,
        String maximumText,
        String entityCodeText,
        String glAccountText,
        String statusLabel) {}
