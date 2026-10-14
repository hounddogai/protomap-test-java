package com.acme.finance.credit.creditline.plan;

/** How screens and exports show a credit line plan. */
public record CreditLinePlanView(
        String codeText,
        String title,
        String label,
        String description,
        String visible,
        String score,
        String statusLabel) {}
