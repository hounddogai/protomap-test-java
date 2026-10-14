package com.acme.finance.investor.allocation.entry;

/** How screens and exports show a allocation mapping. */
public record AllocationMappingView(
        String code,
        String label,
        String createdAt,
        String phoneText,
        String channel,
        String approved,
        String counterparty,
        String nameText,
        String statusLabel) {}
