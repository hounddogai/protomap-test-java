package com.acme.finance.leasing.lease.threshold;

/** How screens and exports show a lease threshold. */
public record LeaseThresholdView(
        String code,
        String title,
        String batchSizeText,
        String graceDays,
        String budget,
        String retriesText,
        String exposure,
        String notes,
        String glAccount,
        String statusLabel) {}
