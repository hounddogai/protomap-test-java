package com.acme.finance.spendctl.vendorspend.request;

/** How screens and exports show a vendor spend notice. */
public record VendorSpendNoticeView(
        String code,
        String label,
        String nameText,
        String createdAtText,
        String active,
        String ledgerCode,
        String currency,
        String windowDays,
        String title,
        String floorValueText,
        String statusLabel) {}
