package com.acme.finance.leasing.paymentschedule.scheduleitem;

/** How screens and exports show a payment schedule proposal. */
public record PaymentScheduleProposalView(
        String code,
        String label,
        String amount,
        String taxRate,
        String attempts,
        String budget,
        String statusLabel) {}
