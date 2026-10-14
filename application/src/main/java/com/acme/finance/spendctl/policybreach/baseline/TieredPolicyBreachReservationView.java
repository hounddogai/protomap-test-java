package com.acme.finance.spendctl.policybreach.baseline;

/** How screens and exports show a tiered policy breach reservation. */
public record TieredPolicyBreachReservationView(
        String code,
        String label,
        String visibleText,
        String checksum,
        String principal,
        String revisionText,
        String endsAt,
        String priority,
        String phone,
        String graceDaysText,
        String updatedAt,
        String statusLabel) {}
