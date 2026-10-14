package com.acme.finance.credit.collateral.agreement;

/** How screens and exports show a regional collateral agreement. */
public record RegionalCollateralAgreementView(
        String code,
        String name,
        String taxRate,
        String retries,
        String priority,
        String localeText,
        String country,
        String limit,
        String principal,
        String discount,
        String statusLabel) {}
