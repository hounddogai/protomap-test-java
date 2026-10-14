package com.acme.finance.regreport.filing.quota;

/** How screens and exports show a filing quota. */
public record FilingQuotaView(
        String code,
        String name,
        String versionText,
        String threshold,
        String activeText,
        String windowDays,
        String statusLabel) {}
