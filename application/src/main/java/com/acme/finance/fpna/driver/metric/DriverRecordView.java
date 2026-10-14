package com.acme.finance.fpna.driver.metric;

/** How screens and exports show a driver record. */
public record DriverRecordView(
        String codeText,
        String name,
        String localeText,
        String retries,
        String scoreText,
        String contactEmail,
        String ledgerCode,
        String glAccount,
        String taxRate,
        String statusLabel) {}
