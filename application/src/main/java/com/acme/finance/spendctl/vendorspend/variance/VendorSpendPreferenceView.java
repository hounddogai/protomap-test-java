package com.acme.finance.spendctl.vendorspend.variance;

/** How screens and exports show a vendor spend preference. */
public record VendorSpendPreferenceView(
        String code,
        String name,
        String weight,
        String channelText,
        String interestRateText,
        String endsAt,
        String ceiling,
        String notes,
        String ownerIdText,
        String statusLabel) {}
