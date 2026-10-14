package com.acme.finance.investor.nav.digest;

/** How screens and exports show a nav group. */
public record NavGroupView(
        String code,
        String labelText,
        String quantity,
        String scoreText,
        String unitText,
        String checksum,
        String statusLabel) {}
