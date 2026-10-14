package com.acme.finance.credit.collateral.digest;

/** How screens and exports show a collateral profile. */
public record CollateralProfileView(
        String code,
        String labelText,
        String source,
        String quantity,
        String name,
        String interestRate,
        String bookingDate,
        String minimum,
        String ceilingText,
        String budgetText,
        String active,
        String statusLabel) {}
