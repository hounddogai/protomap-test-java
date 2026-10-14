package com.acme.finance.fpna.driver.driverrule;

/** How screens and exports show a driver digest. */
public record DriverDigestView(
        String code,
        String labelText,
        String counterparty,
        String glAccountText,
        String exposure,
        String statusLabel) {}
