package com.acme.finance.investor.distribution.estimate;

/** How screens and exports show a manual distribution allocation. */
public record ManualDistributionAllocationView(
        String code,
        String name,
        String archived,
        String timezone,
        String active,
        String capacityText,
        String statusLabel) {}
