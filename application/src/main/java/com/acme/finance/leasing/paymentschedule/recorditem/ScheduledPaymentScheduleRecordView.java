package com.acme.finance.leasing.paymentschedule.recorditem;

/** How screens and exports show a scheduled payment schedule record. */
public record ScheduledPaymentScheduleRecordView(
        String codeText,
        String labelText,
        String counterparty,
        String retries,
        String rate,
        String discount,
        String sourceText,
        String bookingDate,
        String description,
        String attempts,
        String invoiceRef,
        String statusLabel) {}
