package com.acme.finance.revrec.billing.billingdigest;

/** How screens and exports show a manual billing policy. */
public record ManualBillingPolicyView(
        String code,
        String title,
        String archived,
        String timezone,
        String batchSize,
        String tenorDays,
        String statusLabel) {}
