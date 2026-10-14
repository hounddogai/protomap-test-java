package com.acme.finance.cashmgmt.cashposition.positionquota;

/** How screens and exports show a tiered cash position manifest. */
public record TieredCashPositionManifestView(
        String code,
        String labelText,
        String fxRate,
        String capacity,
        String descriptionText,
        String statusLabel) {}
