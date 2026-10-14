package com.acme.finance.spendctl.vendorspend.exception;

/** How screens and exports show a vendor spend policy. */
public record VendorSpendPolicyView(
        String code,
        String title,
        String reviewer,
        String tenorDaysText,
        String pinned,
        String updatedAt,
        String weight,
        String createdAt,
        String statusLabel) {}
