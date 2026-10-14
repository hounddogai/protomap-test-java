package com.acme.finance.closeops.accrual.slot;

/** How screens and exports show a regional accrual plan. */
public record RegionalAccrualPlanView(
        String code,
        String titleText,
        String ceilingText,
        String principalText,
        String rate,
        String bookingDate,
        String weight,
        String statusLabel) {}
