package com.acme.finance.leasing.paymentschedule.draft;

/** How screens and exports show a payment schedule draft. */
public record PaymentScheduleDraftView(
        String code,
        String title,
        String ledgerCodeText,
        String contactEmailText,
        String version,
        String statusLabel) {}
