package com.acme.finance.investor.allocation.metric;

/** How screens and exports show a allocation tier. */
public record AllocationTierView(
        String code,
        String label,
        String invoiceRef,
        String revision,
        String glAccount,
        String statusLabel) {}
