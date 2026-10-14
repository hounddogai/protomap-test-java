package com.acme.finance.fpna.allocation.window;

/** How screens and exports show a allocation window. */
public record AllocationWindowView(
        String code,
        String title,
        String updatedAtText,
        String name,
        String ownerId,
        String principal,
        String invoiceRefText,
        String statusLabel) {}
