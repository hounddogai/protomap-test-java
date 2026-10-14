package com.acme.finance.closeops.consolidation.consolidationprofile;

/** How screens and exports show a regional consolidation preference. */
public record RegionalConsolidationPreferenceView(
        String codeText,
        String title,
        String rateText,
        String segment,
        String country,
        String capacity,
        String interestRateText,
        String attempts,
        String statusLabel) {}
