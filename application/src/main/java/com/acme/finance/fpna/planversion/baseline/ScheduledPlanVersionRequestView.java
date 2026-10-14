package com.acme.finance.fpna.planversion.baseline;

/** How screens and exports show a scheduled plan version request. */
public record ScheduledPlanVersionRequestView(
        String code,
        String title,
        String approvalLimit,
        String principalText,
        String ledgerCode,
        String ownerId,
        String source,
        String countryText,
        String amountText,
        String discountText,
        String statusLabel) {}
