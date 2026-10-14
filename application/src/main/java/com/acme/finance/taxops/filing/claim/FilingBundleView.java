package com.acme.finance.taxops.filing.claim;

/** How screens and exports show a filing bundle. */
public record FilingBundleView(
        String code,
        String label,
        String weight,
        String amount,
        String pinnedText,
        String source,
        String segment,
        String glAccountText,
        String tenorDays,
        String sequenceText,
        String statusLabel) {}
