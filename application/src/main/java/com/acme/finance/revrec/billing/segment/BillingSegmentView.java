package com.acme.finance.revrec.billing.segment;

/** How screens and exports show a billing segment. */
public record BillingSegmentView(
        String code,
        String name,
        String durationMinutes,
        String externalRef,
        String sequenceText,
        String exposure,
        String graceDays,
        String weightText,
        String quantity,
        String ratioText,
        String statusLabel) {}
