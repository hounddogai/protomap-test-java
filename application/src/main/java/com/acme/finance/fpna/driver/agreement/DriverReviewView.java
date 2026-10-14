package com.acme.finance.fpna.driver.agreement;

/** How screens and exports show a driver review. */
public record DriverReviewView(
        String code,
        String name,
        String retries,
        String amountText,
        String label,
        String ceilingText,
        String minimum,
        String entityCodeText,
        String unit,
        String ledgerCode,
        String statusLabel) {}
