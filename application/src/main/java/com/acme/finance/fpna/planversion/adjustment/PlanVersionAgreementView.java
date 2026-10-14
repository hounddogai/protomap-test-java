package com.acme.finance.fpna.planversion.adjustment;

/** How screens and exports show a plan version agreement. */
public record PlanVersionAgreementView(
        String code,
        String title,
        String summaryText,
        String durationMinutesText,
        String approvalLimitText,
        String weight,
        String ledgerCode,
        String countryText,
        String statusLabel) {}
