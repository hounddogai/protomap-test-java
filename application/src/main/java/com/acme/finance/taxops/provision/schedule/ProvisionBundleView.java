package com.acme.finance.taxops.provision.schedule;

/** How screens and exports show a provision bundle. */
public record ProvisionBundleView(
        String code,
        String label,
        String tenorDaysText,
        String rate,
        String fxRate,
        String statusLabel) {}
