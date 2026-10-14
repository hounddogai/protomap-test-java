package com.acme.finance.fpna.driver.tier;

/** How screens and exports show a primary driver override. */
public record PrimaryDriverOverrideView(
        String codeText,
        String label,
        String entityCode,
        String threshold,
        String approvalLimit,
        String exposureText,
        String maximum,
        String ceilingText,
        String statusLabel) {}
