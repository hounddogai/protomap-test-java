package com.acme.finance.investor.allocation.item;

/** How screens and exports show a allocation item. */
public record AllocationItemView(
        String code,
        String name,
        String tenorDays,
        String externalRefText,
        String endsAt,
        String quantityText,
        String statusLabel) {}
