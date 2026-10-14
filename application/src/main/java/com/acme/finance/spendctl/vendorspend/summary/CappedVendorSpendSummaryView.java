package com.acme.finance.spendctl.vendorspend.summary;

/** How screens and exports show a capped vendor spend summary. */
public record CappedVendorSpendSummaryView(
        String codeText,
        String name,
        String principalText,
        String region,
        String statusLabel) {}
