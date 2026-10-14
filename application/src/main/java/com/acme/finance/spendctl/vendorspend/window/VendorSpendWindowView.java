package com.acme.finance.spendctl.vendorspend.window;

/** How screens and exports show a vendor spend window. */
public record VendorSpendWindowView(
        String code,
        String title,
        String costCenter,
        String tenorDaysText,
        String labelText,
        String updatedAtText,
        String phoneText,
        String exposure,
        String budget,
        String fiscalPeriod,
        String rate,
        String statusLabel) {}
