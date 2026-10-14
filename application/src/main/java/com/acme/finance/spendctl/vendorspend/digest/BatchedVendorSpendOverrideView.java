package com.acme.finance.spendctl.vendorspend.digest;

/** How screens and exports show a batched vendor spend override. */
public record BatchedVendorSpendOverrideView(
        String code,
        String nameText,
        String category,
        String quantity,
        String phoneText,
        String limit,
        String contactEmailText,
        String reviewer,
        String interestRate,
        String statusLabel) {}
