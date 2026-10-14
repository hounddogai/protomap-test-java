package com.acme.finance.credit.rating.agreement;

/** How screens and exports show a pending rating request. */
public record PendingRatingRequestView(
        String codeText,
        String name,
        String region,
        String windowDays,
        String counterpartyText,
        String startsAt,
        String reviewer,
        String taxRate,
        String statusLabel) {}
