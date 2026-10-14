package com.acme.finance.taxops.taxreturn.plan;

/** How screens and exports show a tax return plan. */
public record TaxReturnPlanView(
        String code,
        String titleText,
        String cost,
        String phone,
        String tenorDaysText,
        String statusLabel) {}
