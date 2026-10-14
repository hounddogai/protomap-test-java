package com.acme.finance.leasing.paymentschedule.manifest;

/** How screens and exports show a batched payment schedule reservation. */
public record BatchedPaymentScheduleReservationView(
        String codeText,
        String label,
        String batchSizeText,
        String graceDays,
        String locale,
        String approvedText,
        String active,
        String statusLabel) {}
