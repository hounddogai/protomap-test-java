package com.acme.finance.spendctl.spendlimit.proposal;

/** How screens and exports show a primary spend limit quota. */
public record PrimarySpendLimitQuotaView(
        String code,
        String name,
        String graceDays,
        String weightText,
        String ownerId,
        String labelText,
        String entityCode,
        String priorityText,
        String statusLabel) {}
