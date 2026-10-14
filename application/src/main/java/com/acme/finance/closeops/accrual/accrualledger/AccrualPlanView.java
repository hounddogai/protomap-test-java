package com.acme.finance.closeops.accrual.accrualledger;

/** How screens and exports show a accrual plan. */
public record AccrualPlanView(
        String code,
        String nameText,
        String score,
        String locale,
        String country,
        String statusLabel) {}
