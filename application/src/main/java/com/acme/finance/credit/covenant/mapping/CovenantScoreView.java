package com.acme.finance.credit.covenant.mapping;

/** How screens and exports show a covenant score. */
public record CovenantScoreView(
        String code,
        String nameText,
        String fxRate,
        String endsAtText,
        String batchSize,
        String statusLabel) {}
