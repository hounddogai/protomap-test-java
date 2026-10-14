package com.acme.finance.spendctl.policybreach.plan;

/** How screens and exports show a policy breach plan. */
public record PolicyBreachPlanView(
        String code,
        String nameText,
        String budgetText,
        String startsAt,
        String fxRate,
        String windowDays,
        String title,
        String margin,
        String invoiceRef,
        String fiscalPeriod,
        String capacity,
        String statusLabel) {}
