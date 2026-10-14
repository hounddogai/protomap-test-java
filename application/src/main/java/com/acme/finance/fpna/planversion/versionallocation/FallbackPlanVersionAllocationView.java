package com.acme.finance.fpna.planversion.versionallocation;

/** How screens and exports show a fallback plan version allocation. */
public record FallbackPlanVersionAllocationView(
        String code,
        String label,
        String summary,
        String interestRate,
        String version,
        String statusLabel) {}
