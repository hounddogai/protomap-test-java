package com.acme.finance.leasing.paymentschedule.schedulerequest;

/** How screens and exports show a pending payment schedule request. */
public record PendingPaymentScheduleRequestView(
        String codeText,
        String title,
        String interestRate,
        String counterparty,
        String statusLabel) {}
