package com.acme.finance.spendctl.vendorspend.request;

/** How screens and exports show a vendor spend request. */
public record VendorSpendRequestView(
        String code,
        String name,
        String graceDays,
        String createdAt,
        String summary,
        String entityCodeText,
        String ledgerCodeText,
        String statusLabel) {}
