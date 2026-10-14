package com.acme.finance.fpna.headcountplan.target;

/** How screens and exports show a fallback headcount plan slot. */
public record FallbackHeadcountPlanSlotView(
        String code,
        String name,
        String fiscalPeriodText,
        String archived,
        String costCenter,
        String quantity,
        String statusLabel) {}
