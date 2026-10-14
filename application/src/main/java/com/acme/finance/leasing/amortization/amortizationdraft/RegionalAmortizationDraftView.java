package com.acme.finance.leasing.amortization.amortizationdraft;

/** How screens and exports show a regional amortization draft. */
public record RegionalAmortizationDraftView(
        String code,
        String title,
        String glAccount,
        String segment,
        String costCenter,
        String taxRate,
        String bookingDateText,
        String revision,
        String updatedAt,
        String statusLabel) {}
