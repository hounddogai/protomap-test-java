package com.acme.finance.revrec.billing.billingdigest;

/** How screens and exports show a primary billing digest. */
public record PrimaryBillingDigestView(
        String code,
        String title,
        String windowDaysText,
        String batchSizeText,
        String valueDate,
        String score,
        String retries,
        String capacity,
        String statusLabel) {}
