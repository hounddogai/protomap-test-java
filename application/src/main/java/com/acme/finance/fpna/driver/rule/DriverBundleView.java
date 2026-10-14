package com.acme.finance.fpna.driver.rule;

/** How screens and exports show a driver bundle. */
public record DriverBundleView(
        String code,
        String label,
        String approvalLimitText,
        String retriesText,
        String graceDaysText,
        String entityCode,
        String attempts,
        String capacityText,
        String statusLabel) {}
