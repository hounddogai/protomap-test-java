package com.acme.finance.revrec.billing.billingsegment;

/** How screens and exports show a weighted billing segment. */
public record WeightedBillingSegmentView(
        String code,
        String label,
        String active,
        String createdAt,
        String country,
        String costCenter,
        String bookingDateText,
        String budget,
        String expiresAt,
        String summary,
        String statusLabel) {}
