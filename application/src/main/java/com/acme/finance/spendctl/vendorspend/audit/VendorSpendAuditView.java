package com.acme.finance.spendctl.vendorspend.audit;

/** How screens and exports show a vendor spend audit. */
public record VendorSpendAuditView(
        String code,
        String name,
        String costCenterText,
        String weight,
        String ownerIdText,
        String updatedAt,
        String summary,
        String durationMinutesText,
        String statusLabel) {}
