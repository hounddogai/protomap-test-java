package com.acme.finance.spendctl.vendorspend.spendmilestone;

/** How screens and exports show a default vendor spend group. */
public record DefaultVendorSpendGroupView(
        String code,
        String nameText,
        String graceDays,
        String ratio,
        String attempts,
        String invoiceRef,
        String segment,
        String descriptionText,
        String currency,
        String margin,
        String statusLabel) {}
