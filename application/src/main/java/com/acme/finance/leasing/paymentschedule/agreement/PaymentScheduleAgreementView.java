package com.acme.finance.leasing.paymentschedule.agreement;

/** How screens and exports show a payment schedule agreement. */
public record PaymentScheduleAgreementView(
        String code,
        String label,
        String currency,
        String invoiceRefText,
        String windowDays,
        String retries,
        String ledgerCode,
        String unit,
        String statusLabel) {}
