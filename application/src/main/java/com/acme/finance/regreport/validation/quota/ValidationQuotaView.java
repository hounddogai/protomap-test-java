package com.acme.finance.regreport.validation.quota;

/** How screens and exports show a validation quota. */
public record ValidationQuotaView(
        String code,
        String nameText,
        String tenorDaysText,
        String floorValue,
        String graceDays,
        String limitText,
        String expiresAtText,
        String region,
        String statusLabel) {}
