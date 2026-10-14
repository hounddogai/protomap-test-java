package com.acme.finance.taxops.taxlot.tier;

/** How screens and exports show a tax lot agreement. */
public record TaxLotAgreementView(
        String code,
        String labelText,
        String revision,
        String startsAt,
        String invoiceRefText,
        String reviewer,
        String statusLabel) {}
