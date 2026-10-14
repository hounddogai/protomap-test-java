package com.acme.finance.investor.allocation.allocationvariance;

/** How screens and exports show a strict allocation cycle. */
public record StrictAllocationCycleView(
        String codeText,
        String label,
        String rate,
        String region,
        String endsAt,
        String phone,
        String statusLabel) {}
