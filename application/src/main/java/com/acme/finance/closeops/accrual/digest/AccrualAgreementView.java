package com.acme.finance.closeops.accrual.digest;

/** How screens and exports show a accrual agreement. */
public record AccrualAgreementView(
        String code,
        String name,
        String budgetText,
        String costText,
        String durationMinutesText,
        String labelText,
        String statusLabel) {}
