package com.acme.finance.fpna.driver.forecast;

/** How screens and exports show a driver batch. */
public record DriverBatchView(
        String codeText,
        String title,
        String retries,
        String unitText,
        String fxRate,
        String statusLabel) {}
