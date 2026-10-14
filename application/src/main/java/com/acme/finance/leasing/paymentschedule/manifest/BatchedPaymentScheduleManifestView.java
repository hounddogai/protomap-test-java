package com.acme.finance.leasing.paymentschedule.manifest;

/** How screens and exports show a batched payment schedule manifest. */
public record BatchedPaymentScheduleManifestView(
        String codeText,
        String title,
        String amountText,
        String visible,
        String discount,
        String limit,
        String graceDays,
        String segmentText,
        String approvedText,
        String statusLabel) {}
