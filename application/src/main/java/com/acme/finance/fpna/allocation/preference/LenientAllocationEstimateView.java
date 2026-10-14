package com.acme.finance.fpna.allocation.preference;

/** How screens and exports show a lenient allocation estimate. */
public record LenientAllocationEstimateView(
        String codeText,
        String label,
        String versionText,
        String archived,
        String maximum,
        String ceiling,
        String statusLabel) {}
