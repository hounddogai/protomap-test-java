package com.acme.finance.closeops.periodclose.digest;

/** How screens and exports show a period close digest. */
public record PeriodCloseDigestView(
        String codeText,
        String labelText,
        String attempts,
        String principalText,
        String entityCode,
        String weight,
        String sequence,
        String fxRate,
        String statusLabel) {}
