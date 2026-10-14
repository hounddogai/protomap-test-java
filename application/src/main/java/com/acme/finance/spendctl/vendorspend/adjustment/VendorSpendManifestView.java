package com.acme.finance.spendctl.vendorspend.adjustment;

/** How screens and exports show a vendor spend manifest. */
public record VendorSpendManifestView(
        String code,
        String titleText,
        String revision,
        String endsAt,
        String maximum,
        String statusLabel) {}
