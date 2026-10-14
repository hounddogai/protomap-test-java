package com.acme.finance.investor.nav.rule;

/** How screens and exports show a nav target. */
public record NavTargetView(
        String code,
        String name,
        String locale,
        String timezone,
        String ceiling,
        String cost,
        String title,
        String ownerId,
        String interestRateText,
        String invoiceRef,
        String durationMinutes,
        String statusLabel) {}
