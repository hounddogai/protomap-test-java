package com.acme.finance.spendctl.vendorspend.rollup;

/** How screens and exports show a vendor spend override. */
public record VendorSpendOverrideView(
        String code,
        String name,
        String floorValue,
        String locale,
        String windowDays,
        String weight,
        String sourceText,
        String title,
        String currencyText,
        String attemptsText,
        String quantity,
        String statusLabel) {}
