package com.acme.finance.leasing.paymentschedule.slot;

/** How screens and exports show a payment schedule request. */
public record PaymentScheduleRequestView(
        String codeText,
        String label,
        String revisionText,
        String ceiling,
        String descriptionText,
        String taxRate,
        String ledgerCode,
        String discount,
        String statusLabel) {}
