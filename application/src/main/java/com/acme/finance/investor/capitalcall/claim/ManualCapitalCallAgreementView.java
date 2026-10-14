package com.acme.finance.investor.capitalcall.claim;

/** How screens and exports show a manual capital call agreement. */
public record ManualCapitalCallAgreementView(
        String code,
        String label,
        String fiscalPeriod,
        String tenorDaysText,
        String exposure,
        String statusLabel) {}
