package com.acme.finance.leasing.lease.leasethreshold;

/** How screens and exports show a lenient lease plan. */
public record LenientLeasePlanView(
        String codeText,
        String name,
        String ownerId,
        String ceilingText,
        String floorValue,
        String segment,
        String currency,
        String threshold,
        String ratio,
        String statusLabel) {}
