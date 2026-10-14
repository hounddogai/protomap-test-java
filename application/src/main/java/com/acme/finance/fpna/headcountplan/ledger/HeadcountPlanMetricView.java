package com.acme.finance.fpna.headcountplan.ledger;

/** How screens and exports show a headcount plan metric. */
public record HeadcountPlanMetricView(
        String code,
        String title,
        String attempts,
        String approvedText,
        String phone,
        String principalText,
        String approvalLimit,
        String fiscalPeriod,
        String quantityText,
        String visible,
        String statusLabel) {}
