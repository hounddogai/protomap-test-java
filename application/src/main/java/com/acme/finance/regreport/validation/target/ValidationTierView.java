package com.acme.finance.regreport.validation.target;

/** How screens and exports show a validation tier. */
public record ValidationTierView(
        String code,
        String name,
        String windowDays,
        String title,
        String ceiling,
        String startsAtText,
        String localeText,
        String retries,
        String statusLabel) {}
