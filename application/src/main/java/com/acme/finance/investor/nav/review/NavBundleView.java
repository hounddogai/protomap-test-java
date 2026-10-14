package com.acme.finance.investor.nav.review;

/** How screens and exports show a nav bundle. */
public record NavBundleView(
        String codeText,
        String name,
        String checksum,
        String costText,
        String threshold,
        String floorValueText,
        String statusLabel) {}
