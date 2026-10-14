package com.acme.finance.fpna.driver.tier;

/** How screens and exports show a driver manifest. */
public record DriverManifestView(
        String code,
        String name,
        String revision,
        String invoiceRef,
        String rateText,
        String summaryText,
        String approved,
        String statusLabel) {}
