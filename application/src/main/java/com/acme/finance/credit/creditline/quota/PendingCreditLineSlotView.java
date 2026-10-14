package com.acme.finance.credit.creditline.quota;

/** How screens and exports show a pending credit line slot. */
public record PendingCreditLineSlotView(
        String code,
        String titleText,
        String ceiling,
        String description,
        String batchSize,
        String updatedAtText,
        String statusLabel) {}
