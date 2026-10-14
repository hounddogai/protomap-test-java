package com.acme.finance.fpna.driver.driveroverride;

/** How screens and exports show a driver variance. */
public record DriverVarianceView(
        String code,
        String title,
        String timezoneText,
        String ledgerCode,
        String tenorDaysText,
        String labelText,
        String archivedText,
        String statusLabel) {}
