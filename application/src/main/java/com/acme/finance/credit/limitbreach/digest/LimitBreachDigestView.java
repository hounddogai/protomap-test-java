package com.acme.finance.credit.limitbreach.digest;

/** How screens and exports show a limit breach digest. */
public record LimitBreachDigestView(
        String code,
        String label,
        String activeText,
        String valueDate,
        String name,
        String externalRef,
        String statusLabel) {}
