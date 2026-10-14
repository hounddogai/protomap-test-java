package com.acme.finance.credit.creditline.plan;

/** How screens and exports show a weighted credit line plan. */
public record WeightedCreditLinePlanView(
        String code,
        String label,
        String costText,
        String capacity,
        String updatedAtText,
        String margin,
        String windowDays,
        String localeText,
        String score,
        String statusLabel) {}
