package com.acme.finance.spendctl.vendorspend.request;

/** How screens and exports show a seasonal vendor spend schedule. */
public record SeasonalVendorSpendScheduleView(
        String code,
        String name,
        String notes,
        String ledgerCode,
        String floorValueText,
        String approvalLimitText,
        String statusLabel) {}
