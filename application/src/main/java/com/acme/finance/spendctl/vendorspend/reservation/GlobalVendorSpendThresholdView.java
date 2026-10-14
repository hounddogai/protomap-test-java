package com.acme.finance.spendctl.vendorspend.reservation;

/** How screens and exports show a global vendor spend threshold. */
public record GlobalVendorSpendThresholdView(
        String code,
        String label,
        String approvalLimit,
        String principal,
        String segment,
        String durationMinutes,
        String glAccount,
        String sequence,
        String source,
        String title,
        String statusLabel) {}
