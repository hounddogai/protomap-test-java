package com.acme.finance.investor.allocation.window;

/** How screens and exports show a allocation target. */
public record AllocationTargetView(
        String code,
        String labelText,
        String discount,
        String ratio,
        String name,
        String entityCode,
        String archived,
        String invoiceRef,
        String statusLabel) {}
