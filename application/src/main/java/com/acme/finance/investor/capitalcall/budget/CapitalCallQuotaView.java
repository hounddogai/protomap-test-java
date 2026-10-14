package com.acme.finance.investor.capitalcall.budget;

/** How screens and exports show a capital call quota. */
public record CapitalCallQuotaView(
        String code,
        String label,
        String createdAt,
        String ratio,
        String notes,
        String category,
        String statusLabel) {}
