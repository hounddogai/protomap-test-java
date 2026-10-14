package com.acme.finance.fpna.allocation.policy;

/** How screens and exports show a strict allocation policy. */
public record StrictAllocationPolicyView(
        String code,
        String name,
        String label,
        String archived,
        String quantity,
        String exposure,
        String externalRefText,
        String discount,
        String statusLabel) {}
