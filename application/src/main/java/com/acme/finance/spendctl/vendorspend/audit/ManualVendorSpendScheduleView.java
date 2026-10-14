package com.acme.finance.spendctl.vendorspend.audit;

/** How screens and exports show a manual vendor spend schedule. */
public record ManualVendorSpendScheduleView(
        String code,
        String titleText,
        String interestRateText,
        String approved,
        String segment,
        String country,
        String floorValue,
        String statusLabel) {}
