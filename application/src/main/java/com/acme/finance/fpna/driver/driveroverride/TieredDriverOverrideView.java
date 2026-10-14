package com.acme.finance.fpna.driver.driveroverride;

/** How screens and exports show a tiered driver override. */
public record TieredDriverOverrideView(
        String code,
        String labelText,
        String limitText,
        String segment,
        String checksum,
        String costCenter,
        String statusLabel) {}
