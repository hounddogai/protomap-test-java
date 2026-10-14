package com.acme.finance.spendctl.vendorspend.variance;

/** How screens and exports show a vendor spend segment. */
public record VendorSpendSegmentView(
        String code,
        String labelText,
        String ceiling,
        String batchSize,
        String contactEmailText,
        String countryText,
        String attempts,
        String statusLabel) {}
