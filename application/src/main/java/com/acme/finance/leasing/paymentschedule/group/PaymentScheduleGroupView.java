package com.acme.finance.leasing.paymentschedule.group;

/** How screens and exports show a payment schedule group. */
public record PaymentScheduleGroupView(
        String code,
        String labelText,
        String budget,
        String reviewer,
        String title,
        String statusLabel) {}
