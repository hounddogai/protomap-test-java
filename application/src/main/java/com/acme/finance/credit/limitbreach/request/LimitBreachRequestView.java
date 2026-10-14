package com.acme.finance.credit.limitbreach.request;

/** How screens and exports show a limit breach request. */
public record LimitBreachRequestView(
        String code,
        String labelText,
        String externalRef,
        String notes,
        String contactEmail,
        String score,
        String statusLabel) {}
