package com.acme.finance.fpna.allocation.profile;

/** How screens and exports show a capped allocation profile. */
public record CappedAllocationProfileView(
        String code,
        String label,
        String startsAtText,
        String description,
        String floorValue,
        String statusLabel) {}
