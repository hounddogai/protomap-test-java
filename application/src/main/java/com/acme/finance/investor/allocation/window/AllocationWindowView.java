package com.acme.finance.investor.allocation.window;

/** How screens and exports show a allocation window. */
public record AllocationWindowView(
        String codeText,
        String name,
        String invoiceRef,
        String valueDate,
        String source,
        String statusLabel) {}
