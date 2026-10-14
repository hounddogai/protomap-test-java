package com.acme.finance.fpna.variance.recorditem;

/** How screens and exports show a variance profile. */
public record VarianceProfileView(
        String code,
        String name,
        String ownerIdText,
        String taxRate,
        String costText,
        String pinned,
        String country,
        String amountText,
        String bookingDate,
        String statusLabel) {}
