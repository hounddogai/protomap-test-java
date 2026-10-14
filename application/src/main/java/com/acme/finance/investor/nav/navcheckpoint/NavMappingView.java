package com.acme.finance.investor.nav.navcheckpoint;

/** How screens and exports show a nav mapping. */
public record NavMappingView(
        String code,
        String title,
        String revision,
        String priorityText,
        String checksum,
        String endsAtText,
        String weight,
        String graceDays,
        String segment,
        String fxRate,
        String statusLabel) {}
