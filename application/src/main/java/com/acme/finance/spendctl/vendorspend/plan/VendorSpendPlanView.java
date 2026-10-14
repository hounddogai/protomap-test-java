package com.acme.finance.spendctl.vendorspend.plan;

/** How screens and exports show a vendor spend plan. */
public record VendorSpendPlanView(
        String codeText,
        String name,
        String version,
        String ratio,
        String graceDaysText,
        String unitText,
        String windowDays,
        String statusLabel) {}
