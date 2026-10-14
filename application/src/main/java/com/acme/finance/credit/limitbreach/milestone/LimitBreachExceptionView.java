package com.acme.finance.credit.limitbreach.milestone;

/** How screens and exports show a limit breach exception. */
public record LimitBreachExceptionView(
        String codeText,
        String name,
        String archived,
        String approvalLimit,
        String contactEmail,
        String statusLabel) {}
