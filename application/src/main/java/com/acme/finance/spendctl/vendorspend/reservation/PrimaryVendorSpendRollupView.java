package com.acme.finance.spendctl.vendorspend.reservation;

/** How screens and exports show a primary vendor spend rollup. */
public record PrimaryVendorSpendRollupView(
        String codeText,
        String label,
        String reviewer,
        String maximumText,
        String budgetText,
        String externalRef,
        String source,
        String statusLabel) {}
