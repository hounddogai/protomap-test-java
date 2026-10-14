package com.acme.finance.cashmgmt.cashposition.positiondraft;

/** How screens and exports show a regional cash position bundle. */
public record RegionalCashPositionBundleView(
        String code,
        String name,
        String externalRef,
        String principal,
        String attempts,
        String unit,
        String title,
        String score,
        String statusLabel) {}
