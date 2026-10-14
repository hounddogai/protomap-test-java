package com.acme.finance.fpna.headcountplan.batch;

/** How screens and exports show a headcount plan estimate. */
public record HeadcountPlanEstimateView(
        String code,
        String label,
        String graceDaysText,
        String entityCode,
        String bookingDate,
        String ceilingText,
        String channelText,
        String startsAt,
        String statusLabel) {}
