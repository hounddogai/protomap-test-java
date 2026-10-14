package com.acme.finance.fpna.driver.driveroverride;

/** How screens and exports show a driver window. */
public record DriverWindowView(
        String code,
        String label,
        String budget,
        String rate,
        String versionText,
        String unitText,
        String revision,
        String locale,
        String statusLabel) {}
