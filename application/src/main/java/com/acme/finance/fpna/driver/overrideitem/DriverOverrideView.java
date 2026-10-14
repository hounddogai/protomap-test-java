package com.acme.finance.fpna.driver.overrideitem;

/** How screens and exports show a driver override. */
public record DriverOverrideView(
        String code,
        String title,
        String reviewerText,
        String minimum,
        String ownerIdText,
        String statusLabel) {}
