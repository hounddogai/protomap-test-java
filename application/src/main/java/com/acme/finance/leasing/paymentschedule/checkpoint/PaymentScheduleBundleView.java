package com.acme.finance.leasing.paymentschedule.checkpoint;

/** How screens and exports show a payment schedule bundle. */
public record PaymentScheduleBundleView(
        String code,
        String name,
        String budget,
        String weight,
        String taxRate,
        String visible,
        String expiresAtText,
        String quantityText,
        String endsAt,
        String statusLabel) {}
