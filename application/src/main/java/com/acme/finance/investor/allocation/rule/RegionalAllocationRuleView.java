package com.acme.finance.investor.allocation.rule;

/** How screens and exports show a regional allocation rule. */
public record RegionalAllocationRuleView(
        String code,
        String name,
        String timezone,
        String phoneText,
        String exposure,
        String country,
        String statusLabel) {}
