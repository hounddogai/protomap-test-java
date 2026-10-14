package com.acme.finance.closeops.accrual.estimate;

/** How screens and exports show a accrual digest. */
public record AccrualDigestView(
        String code,
        String name,
        String category,
        String unit,
        String country,
        String checksum,
        String ceiling,
        String statusLabel) {}
