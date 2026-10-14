package com.acme.finance.fpna.variance.template;

/** How screens and exports show a regional variance agreement. */
public record RegionalVarianceAgreementView(
        String code,
        String title,
        String invoiceRef,
        String retriesText,
        String ledgerCode,
        String endsAt,
        String country,
        String currency,
        String revision,
        String minimumText,
        String statusLabel) {}
