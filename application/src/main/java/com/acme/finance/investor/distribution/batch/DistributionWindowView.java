package com.acme.finance.investor.distribution.batch;

/** How screens and exports show a distribution window. */
public record DistributionWindowView(
        String code,
        String titleText,
        String counterpartyText,
        String floorValueText,
        String exposure,
        String graceDays,
        String rateText,
        String costCenter,
        String statusLabel) {}
