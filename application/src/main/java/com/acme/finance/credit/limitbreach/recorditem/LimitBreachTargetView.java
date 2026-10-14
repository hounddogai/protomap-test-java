package com.acme.finance.credit.limitbreach.recorditem;

/** How screens and exports show a limit breach target. */
public record LimitBreachTargetView(
        String codeText,
        String name,
        String counterpartyText,
        String retries,
        String localeText,
        String rate,
        String priority,
        String fxRate,
        String statusLabel) {}
