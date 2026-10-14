package com.acme.finance.cashmgmt.sweep.policy;

/** How screens and exports show a primary sweep rule. */
public record PrimarySweepRuleView(
        String code,
        String name,
        String description,
        String sourceText,
        String exposure,
        String floorValue,
        String approvalLimit,
        String statusLabel) {}
