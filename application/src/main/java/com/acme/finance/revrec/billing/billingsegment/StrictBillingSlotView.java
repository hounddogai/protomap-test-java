package com.acme.finance.revrec.billing.billingsegment;

/** How screens and exports show a strict billing slot. */
public record StrictBillingSlotView(
        String code,
        String title,
        String batchSize,
        String attemptsText,
        String priority,
        String archivedText,
        String revision,
        String externalRef,
        String phone,
        String discount,
        String statusLabel) {}
