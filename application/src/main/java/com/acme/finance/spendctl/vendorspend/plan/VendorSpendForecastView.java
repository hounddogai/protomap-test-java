package com.acme.finance.spendctl.vendorspend.plan;

/** How screens and exports show a vendor spend forecast. */
public record VendorSpendForecastView(
        String codeText,
        String titleText,
        String budgetText,
        String segmentText,
        String phoneText,
        String externalRef,
        String statusLabel) {}
