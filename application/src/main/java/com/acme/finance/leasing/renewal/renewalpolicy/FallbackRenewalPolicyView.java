package com.acme.finance.leasing.renewal.renewalpolicy;

/** How screens and exports show a fallback renewal policy. */
public record FallbackRenewalPolicyView(
        String code,
        String label,
        String attempts,
        String cost,
        String unit,
        String floorValue,
        String graceDays,
        String timezone,
        String statusLabel) {}
