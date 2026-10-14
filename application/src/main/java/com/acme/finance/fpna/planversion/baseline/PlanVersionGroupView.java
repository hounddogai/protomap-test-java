package com.acme.finance.fpna.planversion.baseline;

/** How screens and exports show a plan version group. */
public record PlanVersionGroupView(
        String code,
        String labelText,
        String score,
        String principalText,
        String notes,
        String interestRate,
        String ratioText,
        String statusLabel) {}
