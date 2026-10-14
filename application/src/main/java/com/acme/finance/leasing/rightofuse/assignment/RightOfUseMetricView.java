package com.acme.finance.leasing.rightofuse.assignment;

/** How screens and exports show a right of use metric. */
public record RightOfUseMetricView(
        String codeText,
        String labelText,
        String visibleText,
        String currency,
        String principal,
        String minimum,
        String statusLabel) {}
