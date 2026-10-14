package com.acme.finance.revrec.billing.checkpoint;

/** How screens and exports show a billing tier. */
public record BillingTierView(
        String code,
        String title,
        String weightText,
        String reviewer,
        String endsAt,
        String pinned,
        String statusLabel) {}
