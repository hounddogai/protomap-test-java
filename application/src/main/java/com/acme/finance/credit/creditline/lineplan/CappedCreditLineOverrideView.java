package com.acme.finance.credit.creditline.lineplan;

/** How screens and exports show a capped credit line override. */
public record CappedCreditLineOverrideView(
        String code,
        String label,
        String fiscalPeriod,
        String retries,
        String phone,
        String unit,
        String approved,
        String statusLabel) {}
