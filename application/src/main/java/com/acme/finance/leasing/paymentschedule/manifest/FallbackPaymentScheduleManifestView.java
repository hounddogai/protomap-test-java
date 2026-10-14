package com.acme.finance.leasing.paymentschedule.manifest;

/** How screens and exports show a fallback payment schedule manifest. */
public record FallbackPaymentScheduleManifestView(
        String codeText,
        String label,
        String principal,
        String interestRate,
        String externalRef,
        String statusLabel) {}
