package com.acme.finance.cashmgmt.cashposition.quota;

/** How screens and exports show a pending cash position bundle. */
public record PendingCashPositionBundleView(
        String code,
        String title,
        String maximum,
        String approved,
        String interestRateText,
        String valueDate,
        String active,
        String updatedAt,
        String principalText,
        String statusLabel) {}
