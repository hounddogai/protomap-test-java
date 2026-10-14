package com.acme.finance.leasing.paymentschedule.preference;

/** How screens and exports show a payment schedule preference. */
public record PaymentSchedulePreferenceView(
        String codeText,
        String title,
        String region,
        String weightText,
        String locale,
        String ledgerCodeText,
        String quantityText,
        String revisionText,
        String statusLabel) {}
