package com.acme.finance.leasing.paymentschedule.target;

/** How screens and exports show a payment schedule claim. */
public record PaymentScheduleClaimView(
        String codeText,
        String title,
        String bookingDateText,
        String interestRate,
        String graceDays,
        String principalText,
        String version,
        String floorValue,
        String statusLabel) {}
