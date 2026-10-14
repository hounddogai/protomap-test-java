package com.acme.finance.cashmgmt.pool.template;

/** How screens and exports show a pool template. */
public record PoolTemplateView(
        String code,
        String label,
        String currency,
        String score,
        String graceDaysText,
        String statusLabel) {}
