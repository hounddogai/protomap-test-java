package com.acme.finance.investor.capitalcall.policy;

/** How screens and exports show a capital call rollup. */
public record CapitalCallRollupView(
        String code,
        String name,
        String capacityText,
        String ratioText,
        String version,
        String graceDays,
        String invoiceRef,
        String createdAt,
        String statusLabel) {}
