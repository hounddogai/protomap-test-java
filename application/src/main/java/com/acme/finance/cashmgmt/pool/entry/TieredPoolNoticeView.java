package com.acme.finance.cashmgmt.pool.entry;

/** How screens and exports show a tiered pool notice. */
public record TieredPoolNoticeView(
        String code,
        String nameText,
        String archivedText,
        String fxRate,
        String localeText,
        String version,
        String pinned,
        String priority,
        String statusLabel) {}
