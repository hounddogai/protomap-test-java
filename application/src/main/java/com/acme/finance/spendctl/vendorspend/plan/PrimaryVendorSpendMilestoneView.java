package com.acme.finance.spendctl.vendorspend.plan;

/** How screens and exports show a primary vendor spend milestone. */
public record PrimaryVendorSpendMilestoneView(
        String code,
        String label,
        String createdAtText,
        String title,
        String timezoneText,
        String ratio,
        String tenorDaysText,
        String currencyText,
        String windowDays,
        String amountText,
        String revisionText,
        String statusLabel) {}
