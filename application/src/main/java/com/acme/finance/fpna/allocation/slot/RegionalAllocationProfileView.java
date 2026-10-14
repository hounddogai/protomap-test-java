package com.acme.finance.fpna.allocation.slot;

/** How screens and exports show a regional allocation profile. */
public record RegionalAllocationProfileView(
        String code,
        String name,
        String rate,
        String startsAt,
        String maximum,
        String floorValue,
        String priority,
        String budget,
        String retriesText,
        String glAccount,
        String score,
        String statusLabel) {}
