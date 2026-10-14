package com.acme.finance.investor.distribution.slot;

/** How screens and exports show a distribution schedule. */
public record DistributionScheduleView(
        String code,
        String name,
        String floorValueText,
        String windowDays,
        String currency,
        String statusLabel) {}
