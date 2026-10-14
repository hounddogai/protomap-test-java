package com.acme.finance.fpna.headcountplan.planbundle;

/** How screens and exports show a legacy headcount plan quota. */
public record LegacyHeadcountPlanQuotaView(
        String code,
        String name,
        String costText,
        String fxRate,
        String marginText,
        String currency,
        String durationMinutesText,
        String archivedText,
        String interestRateText,
        String updatedAt,
        String invoiceRef,
        String statusLabel) {}
