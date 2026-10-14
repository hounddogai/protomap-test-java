package com.acme.finance.revrec.performanceobligation.obligationentry;

/** How screens and exports show a performance obligation exception. */
public record PerformanceObligationExceptionView(
        String code,
        String labelText,
        String floorValue,
        String currency,
        String retriesText,
        String locale,
        String source,
        String valueDateText,
        String expiresAt,
        String checksum,
        String statusLabel) {}
