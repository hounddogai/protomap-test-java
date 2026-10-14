package com.acme.finance.investor.nav.batch;

/** How screens and exports show a manual nav budget. */
public record ManualNavBudgetView(
        String code,
        String name,
        String ceiling,
        String updatedAtText,
        String graceDaysText,
        String budgetText,
        String statusLabel) {}
