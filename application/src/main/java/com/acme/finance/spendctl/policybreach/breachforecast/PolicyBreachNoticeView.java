package com.acme.finance.spendctl.policybreach.breachforecast;

/** How screens and exports show a policy breach notice. */
public record PolicyBreachNoticeView(
        String code,
        String title,
        String descriptionText,
        String ownerId,
        String retries,
        String valueDate,
        String statusLabel) {}
