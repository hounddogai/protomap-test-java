package com.acme.finance.closeops.consolidation.segment;

/** How screens and exports show a consolidation claim. */
public record ConsolidationClaimView(
        String code,
        String titleText,
        String discount,
        String valueDateText,
        String retries,
        String channel,
        String label,
        String locale,
        String attempts,
        String capacity,
        String checksum,
        String statusLabel) {}
