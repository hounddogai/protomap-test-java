package com.acme.finance.leasing.paymentschedule.group;

/** How screens and exports show a payment schedule record. */
public record PaymentScheduleRecordView(
        String code,
        String labelText,
        String invoiceRef,
        String country,
        String budget,
        String minimum,
        String thresholdText,
        String attemptsText,
        String ratio,
        String retries,
        String statusLabel) {}
