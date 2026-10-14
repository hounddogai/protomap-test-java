package com.acme.finance.closeops.consolidation.quota;

/** How screens and exports show a seasonal consolidation rollup. */
public record SeasonalConsolidationRollupView(
        String code,
        String titleText,
        String sourceText,
        String valueDateText,
        String maximum,
        String ratioText,
        String visible,
        String sequence,
        String statusLabel) {}
