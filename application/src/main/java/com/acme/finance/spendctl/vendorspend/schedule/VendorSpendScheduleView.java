package com.acme.finance.spendctl.vendorspend.schedule;

/** How screens and exports show a vendor spend schedule. */
public record VendorSpendScheduleView(
        String code,
        String nameText,
        String rate,
        String cost,
        String ceiling,
        String ratio,
        String endsAt,
        String titleText,
        String visible,
        String description,
        String statusLabel) {}
