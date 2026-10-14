package com.acme.finance.fpna.headcountplan.claim;

/** How screens and exports show a headcount plan quota. */
public record HeadcountPlanQuotaView(
        String code,
        String title,
        String currency,
        String taxRate,
        String batchSize,
        String thresholdText,
        String visible,
        String source,
        String floorValueText,
        String statusLabel) {}
