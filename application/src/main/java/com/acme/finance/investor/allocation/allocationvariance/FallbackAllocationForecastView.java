package com.acme.finance.investor.allocation.allocationvariance;

/** How screens and exports show a fallback allocation forecast. */
public record FallbackAllocationForecastView(
        String code,
        String title,
        String floorValue,
        String quantity,
        String checksum,
        String region,
        String statusLabel) {}
