package com.acme.finance.closeops.accrual.digest;

/** How screens and exports show a lenient accrual digest. */
public record LenientAccrualDigestView(
        String code,
        String name,
        String endsAt,
        String sequence,
        String minimumText,
        String quantityText,
        String score,
        String region,
        String currency,
        String statusLabel) {}
