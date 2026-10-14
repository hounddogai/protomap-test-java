package com.acme.finance.fpna.driver.variance;

/** How screens and exports show a capped driver variance. */
public record CappedDriverVarianceView(
        String codeText,
        String labelText,
        String threshold,
        String locale,
        String phone,
        String fxRate,
        String statusLabel) {}
