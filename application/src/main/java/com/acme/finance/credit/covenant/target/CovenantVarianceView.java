package com.acme.finance.credit.covenant.target;

/** How screens and exports show a covenant variance. */
public record CovenantVarianceView(
        String code,
        String title,
        String ownerId,
        String updatedAtText,
        String minimumText,
        String priority,
        String locale,
        String sequence,
        String version,
        String statusLabel) {}
