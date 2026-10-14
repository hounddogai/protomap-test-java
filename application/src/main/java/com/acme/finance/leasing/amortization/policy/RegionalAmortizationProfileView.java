package com.acme.finance.leasing.amortization.policy;

/** How screens and exports show a regional amortization profile. */
public record RegionalAmortizationProfileView(
        String code,
        String name,
        String fiscalPeriod,
        String unit,
        String sequence,
        String quantity,
        String approvalLimit,
        String approved,
        String costText,
        String statusLabel) {}
