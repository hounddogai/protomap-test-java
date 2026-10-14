package com.acme.finance.spendctl.vendorspend.exception;

/** How screens and exports show a legacy vendor spend record. */
public record LegacyVendorSpendRecordView(
        String codeText,
        String titleText,
        String visibleText,
        String minimum,
        String active,
        String attemptsText,
        String taxRateText,
        String description,
        String timezone,
        String statusLabel) {}
