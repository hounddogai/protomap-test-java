package com.acme.finance.taxops.taxreturn.returngroup;

/** How screens and exports show a rolling tax return group. */
public record RollingTaxReturnGroupView(
        String code,
        String label,
        String ceiling,
        String segment,
        String priorityText,
        String batchSize,
        String externalRef,
        String statusLabel) {}
