package com.acme.finance.cashmgmt.pool.notice;

/** How screens and exports show a strict pool override. */
public record StrictPoolOverrideView(
        String code,
        String titleText,
        String updatedAt,
        String amountText,
        String timezone,
        String priority,
        String exposure,
        String rate,
        String entityCode,
        String version,
        String statusLabel) {}
