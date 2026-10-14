package com.acme.finance.fpna.headcountplan.bundle;

/** How screens and exports show a lenient headcount plan bundle. */
public record LenientHeadcountPlanBundleView(
        String codeText,
        String name,
        String fxRateText,
        String principalText,
        String segment,
        String interestRate,
        String ownerIdText,
        String bookingDate,
        String priority,
        String statusLabel) {}
